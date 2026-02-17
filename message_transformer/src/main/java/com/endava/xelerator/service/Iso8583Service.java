package com.endava.xelerator.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.packager.GenericPackager;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
public class Iso8583Service {

    private final ObjectMapper objectMapper;

    /**
     * Converts an ISO 8583 raw hex message into a Map of field number -> value
     * using the common packager definition.
     */
    public Map<String, String> parseIsoMessage(byte[] isoBytes) throws ISOException, IOException {
        GenericPackager packager = loadPackager();
        ISOMsg isoMsg = new ISOMsg();
        isoMsg.setPackager(packager);
        isoMsg.unpack(isoBytes);

        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("0", isoMsg.getMTI());
        for (int i = 1; i <= isoMsg.getMaxField(); i++) {
            if (isoMsg.hasField(i)) {
                fields.put(String.valueOf(i), isoMsg.getString(i));
            }
        }

        log.debug("Parsed ISO message with MTI={} containing {} fields", isoMsg.getMTI(), fields.size());
        return fields;
    }

    /**
     * Converts a map of field number -> value into a packed ISO 8583 byte array.
     */
    public byte[] packIsoMessage(Map<String, String> fields) throws ISOException {
        GenericPackager packager = loadPackager();
        ISOMsg isoMsg = new ISOMsg();
        isoMsg.setPackager(packager);

        for (Map.Entry<String, String> entry : fields.entrySet()) {
            String fieldNum = entry.getKey();
            String value = entry.getValue();
            if (value == null || value.isBlank()) {
                continue;
            }
            if ("0".equals(fieldNum)) {
                isoMsg.setMTI(value);
            } else {
                isoMsg.set(Integer.parseInt(fieldNum), value);
            }
        }

        byte[] packed = isoMsg.pack();
        log.debug("Packed ISO message with MTI={}, size={} bytes", isoMsg.getMTI(), packed.length);
        return packed;
    }

    /**
     * Parses the FTL output (key=value lines) into a field map.
     */
    public Map<String, String> parseFtlOutput(String ftlOutput) {
        Map<String, String> fields = new LinkedHashMap<>();
        for (String line : ftlOutput.split("\\r?\\n")) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            int eq = line.indexOf('=');
            if (eq > 0) {
                String key = line.substring(0, eq).trim();
                String value = line.substring(eq + 1).trim();
                if (!value.isEmpty()) {
                    fields.put(key, value);
                }
            }
        }
        return fields;
    }

    /**
     * Parses a JSON string into a nested Map structure for FreeMarker consumption.
     */
    public Map<String, Object> parseJsonToMap(String json) throws IOException {
        return objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {});
    }

    private GenericPackager loadPackager() throws ISOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("iso8583/packager.xml");
        if (is == null) {
            throw new ISOException("Packager configuration not found at iso8583/packager.xml");
        }
        return new GenericPackager(is);
    }
}
