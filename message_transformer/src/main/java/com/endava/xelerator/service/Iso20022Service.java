package com.endava.xelerator.service;

import lombok.extern.slf4j.Slf4j;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
public class Iso20022Service {

    /**
     * Validates an ISO 20022 XML message against the XSD schema found in the message set.
     * The XSD is selected based on the root element's namespace.
     *
     * @param xml            the ISO 20022 XML string
     * @param messageSetPath root path of the extracted message set
     */
    public void validateAgainstXsd(String xml, Path messageSetPath) throws Exception {
        String namespace = detectNamespace(xml);
        String xsdFileName = resolveXsdFileName(namespace);
        Path xsdPath = messageSetPath.resolve("xsd").resolve(xsdFileName);

        if (!Files.exists(xsdPath)) {
            log.warn("XSD not found at {}, skipping validation", xsdPath);
            return;
        }

        SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = factory.newSchema(xsdPath.toFile());
        Validator validator = schema.newValidator();
        validator.validate(new StreamSource(new StringReader(xml)));
        log.info("XSD validation passed for namespace={}", namespace);
    }

    /**
     * Parses an ISO 20022 XML string into a flat Map with dot-separated keys.
     * Attributes are stored as "parent.@attrName".
     * <p>
     * Example: {@code <IntrBkSttlmAmt Ccy="EUR">1000</IntrBkSttlmAmt>}
     * becomes: {@code CdtTrfTxInf.IntrBkSttlmAmt -> 1000, CdtTrfTxInf.IntrBkSttlmAmt.Ccy -> EUR}
     */
    public Map<String, String> parseXmlToMap(String xml) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(new InputSource(new StringReader(xml)));

        Map<String, String> result = new LinkedHashMap<>();

        // Skip the <Document> wrapper — start from its first child element
        Element root = doc.getDocumentElement();
        NodeList topChildren = root.getChildNodes();
        for (int i = 0; i < topChildren.getLength(); i++) {
            if (topChildren.item(i) instanceof Element child) {
                // Skip the message type wrapper (e.g. FIToFICstmrCdtTrf) — flatten from its children
                flattenElement(child, "", result);
            }
        }

        log.debug("Parsed ISO 20022 XML into {} fields", result.size());
        return result;
    }

    /**
     * Detects the message type from the ISO 20022 XML namespace.
     * pacs.008 -> payment_request, pacs.002 -> payment_status.
     */
    public String resolveMessageType(String xml) throws Exception {
        String namespace = detectNamespace(xml);
        if (namespace.contains("pacs.008")) {
            return "payment_request";
        } else if (namespace.contains("pacs.002")) {
            return "payment_status";
        }
        throw new IllegalArgumentException("Unsupported ISO 20022 namespace: " + namespace);
    }

    /**
     * Resolves the FTL template name from the canonical messageType for ISO 20022.
     */
    public String resolveMessageTypeFromCanonical(String messageType) {
        if (messageType == null) return "payment_request";
        return switch (messageType) {
            case "PAYMENT_REQUEST" -> "payment_request";
            case "PAYMENT_STATUS" -> "payment_status";
            default -> "payment_request";
        };
    }

    private String detectNamespace(String xml) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(new InputSource(new StringReader(xml)));
        String ns = doc.getDocumentElement().getNamespaceURI();
        if (ns == null || ns.isBlank()) {
            throw new IllegalArgumentException("ISO 20022 XML has no namespace");
        }
        return ns;
    }

    private String resolveXsdFileName(String namespace) {
        // urn:iso:std:iso:20022:tech:xsd:pacs.008.001.08 -> pacs.008.001.08.xsd
        int lastColon = namespace.lastIndexOf(':');
        if (lastColon > 0) {
            return namespace.substring(lastColon + 1) + ".xsd";
        }
        throw new IllegalArgumentException("Cannot derive XSD filename from namespace: " + namespace);
    }

    private void flattenElement(Element element, String prefix, Map<String, String> result) {
        NodeList children = element.getChildNodes();

        // Collect attributes (e.g. Ccy on IntrBkSttlmAmt)
        NamedNodeMap attrs = element.getAttributes();
        for (int i = 0; i < attrs.getLength(); i++) {
            Node attr = attrs.item(i);
            String attrName = attr.getLocalName();
            if (attrName == null) attrName = attr.getNodeName();
            // Skip xmlns attributes
            if (attrName.startsWith("xmlns")) continue;
            String key = prefix.isEmpty() ? element.getLocalName() + "." + attrName
                                          : prefix + "." + element.getLocalName() + "." + attrName;
            result.put(key, attr.getNodeValue());
        }

        // Check if this element has only text content (leaf node)
        boolean hasChildElements = false;
        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i) instanceof Element) {
                hasChildElements = true;
                break;
            }
        }

        String currentPath = prefix.isEmpty() ? element.getLocalName()
                                               : prefix + "." + element.getLocalName();

        if (!hasChildElements) {
            String text = element.getTextContent();
            if (text != null && !text.isBlank()) {
                result.put(currentPath, text.trim());
            }
        } else {
            for (int i = 0; i < children.getLength(); i++) {
                if (children.item(i) instanceof Element child) {
                    flattenElement(child, currentPath, result);
                }
            }
        }
    }
}
