package com.endava.xelerator.service;

import com.endava.xelerator.canonical.CanonicalTransaction;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
public class TransformationService {

    public static final String ISO8583 = "ISO8583";
    public static final String ISO20022 = "ISO20022";
    public static final String ISO_TO_CANONICAL = "iso_to_canonical";
    public static final String CANONICAL_TO_ISO = "canonical_to_iso";
    public static final String ISO_20022_TO_CANONICAL = "iso20022_to_canonical";
    public static final String CANONICAL_TO_ISO_20022 = "canonical_to_iso20022";

    private final Iso8583Service iso8583Service;
    private final Iso20022Service iso20022Service;
    private final TemplateService templateService;
    private final ObjectMapper objectMapper;

    // ─── Public API ─────────────────────────────────────────────────────────────

    /**
     * Converts a raw inbound message (ISO 8583 hex or ISO 20022 XML) to the canonical model.
     * The format-specific logic is selected based on {@code messageSetType}.
     *
     * @param rawMessage     the raw message (hex string for ISO 8583, XML string for ISO 20022)
     * @param messageSetPath the root path of the extracted message set
     * @param messageSetType the message set type ({@link #ISO8583} or {@link #ISO20022})
     * @return CanonicalTransaction
     */
    public CanonicalTransaction isoToCanonical(String rawMessage, Path messageSetPath, String messageSetType) {
        return switch (messageSetType) {
            case ISO20022 -> iso20022ToCanonical(rawMessage, messageSetPath);
            case ISO8583  -> iso8583ToCanonical(rawMessage, messageSetPath);
            default -> throw new TransformationException(
                    "Unsupported message set type: " + messageSetType, null);
        };
    }

    /**
     * Converts the canonical model to a client-specific message (ISO 8583 hex or ISO 20022 XML).
     * The format-specific logic is selected based on {@code messageSetType}.
     *
     * @param canonical      the canonical transaction
     * @param messageSetPath the root path of the extracted message set
     * @param messageSetType the message set type ({@link #ISO8583} or {@link #ISO20022})
     * @return the formatted output (hex for ISO 8583, XML for ISO 20022)
     */
    public String canonicalToIso(CanonicalTransaction canonical, Path messageSetPath, String messageSetType) {
        return switch (messageSetType) {
            case ISO20022 -> canonicalToIso20022(canonical, messageSetPath);
            case ISO8583  -> canonicalToIso8583(canonical, messageSetPath);
            default -> throw new TransformationException(
                    "Unsupported message set type: " + messageSetType, null);
        };
    }

    // ─── ISO 8583 (private) ─────────────────────────────────────────────────────

    private CanonicalTransaction iso8583ToCanonical(String isoHex, Path messageSetPath) {
        try {
            byte[] isoBytes = HexFormat.of().parseHex(isoHex);
            Map<String, String> isoFields = iso8583Service.parseIsoMessage(isoBytes);

            String messageType = resolveIso8583MessageTypeFromMti(isoFields.get("0"));
            Path templatePath = messageSetPath.resolve(ISO_TO_CANONICAL).resolve(messageType + ".ftl");

            Map<String, Object> model = new HashMap<>();
            model.put("iso", isoFields);

            String canonicalJson = templateService.processTemplate(templatePath, model);
            CanonicalTransaction canonical = objectMapper.readValue(canonicalJson, CanonicalTransaction.class);
            log.info("ISO8583->Canonical completed, MTI={}, messageType={}", isoFields.get("0"), messageType);
            return canonical;
        } catch (Exception e) {
            log.error("ISO8583->Canonical failed", e);
            throw new TransformationException("ISO 8583 to Canonical transformation failed: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    private String canonicalToIso8583(CanonicalTransaction canonical, Path messageSetPath) {
        try {
            String messageType = resolveIso8583MessageTypeFromCanonical(canonical);
            Path templatePath = messageSetPath.resolve(CANONICAL_TO_ISO).resolve(messageType + ".ftl");

            Map<String, Object> canonicalMap = objectMapper.convertValue(canonical, Map.class);
            Map<String, Object> model = new HashMap<>();
            model.put("canonical", canonicalMap);

            String ftlOutput = templateService.processTemplate(templatePath, model);
            Map<String, String> isoFields = iso8583Service.parseFtlOutput(ftlOutput);

            byte[] packed = iso8583Service.packIsoMessage(isoFields);
            String isoHex = HexFormat.of().formatHex(packed);
            log.info("Canonical->ISO8583 completed, messageType={}", messageType);
            return isoHex;
        } catch (Exception e) {
            log.error("Canonical->ISO8583 failed", e);
            throw new TransformationException("Canonical to ISO 8583 transformation failed: " + e.getMessage(), e);
        }
    }

    // ─── ISO 20022 (private) ────────────────────────────────────────────────────

    private CanonicalTransaction iso20022ToCanonical(String xml, Path messageSetPath) {
        try {
            iso20022Service.validateAgainstXsd(xml, messageSetPath);

            Map<String, String> xmlFields = iso20022Service.parseXmlToMap(xml);
            String messageType = iso20022Service.resolveMessageType(xml);
            Path templatePath = messageSetPath.resolve(ISO_20022_TO_CANONICAL).resolve(messageType + ".ftl");

            Map<String, Object> model = new HashMap<>();
            model.put("iso20022", xmlFields);

            String canonicalJson = templateService.processTemplate(templatePath, model);
            CanonicalTransaction canonical = objectMapper.readValue(canonicalJson, CanonicalTransaction.class);
            log.info("ISO20022->Canonical completed, messageType={}", messageType);
            return canonical;
        } catch (Exception e) {
            log.error("ISO20022->Canonical failed", e);
            throw new TransformationException("ISO 20022 to Canonical transformation failed: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    private String canonicalToIso20022(CanonicalTransaction canonical, Path messageSetPath) {
        try {
            String messageType = iso20022Service.resolveMessageTypeFromCanonical(canonical.getMessageType());
            Path templatePath = messageSetPath.resolve(CANONICAL_TO_ISO_20022).resolve(messageType + ".ftl");

            Map<String, Object> canonicalMap = objectMapper.convertValue(canonical, Map.class);
            Map<String, Object> model = new HashMap<>();
            model.put("canonical", canonicalMap);

            String xml = templateService.processTemplate(templatePath, model);

            iso20022Service.validateAgainstXsd(xml, messageSetPath);

            log.info("Canonical->ISO20022 completed, messageType={}", messageType);
            return xml;
        } catch (Exception e) {
            log.error("Canonical->ISO20022 failed", e);
            throw new TransformationException("Canonical to ISO 20022 transformation failed: " + e.getMessage(), e);
        }
    }

    // ─── Message type resolution (private) ──────────────────────────────────────

    private String resolveIso8583MessageTypeFromMti(String mti) {
        if (mti == null) return "txn_request";
        return switch (mti) {
            case "0100", "0200", "0220", "0420" -> "txn_request";
            case "0110", "0210", "0230", "0430" -> "txn_response";
            default -> "txn_request";
        };
    }

    private String resolveIso8583MessageTypeFromCanonical(CanonicalTransaction canonical) {
        if (canonical.getMessageType() != null) {
            return switch (canonical.getMessageType()) {
                case "TXN_REQUEST" -> "txn_request";
                case "TXN_RESPONSE" -> "txn_response";
                default -> "txn_request";
            };
        }
        if (canonical.getMti() != null) {
            return resolveIso8583MessageTypeFromMti(canonical.getMti());
        }
        return "txn_request";
    }

    public static class TransformationException extends RuntimeException {
        public TransformationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
