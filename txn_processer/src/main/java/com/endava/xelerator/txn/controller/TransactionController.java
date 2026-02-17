package com.endava.xelerator.txn.controller;

import com.endava.xelerator.canonical.CanonicalTransaction;
import com.endava.xelerator.service.TransformationService;
import com.endava.xelerator.txn.entity.Transaction;
import com.endava.xelerator.txn.repository.TransactionRepository;
import com.endava.xelerator.txn.service.MessageSetStorageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/txn")
@RequiredArgsConstructor
public class TransactionController {

    private final TransformationService transformationService;
    private final MessageSetStorageService messageSetStorageService;
    private final TransactionRepository transactionRepository;
    private final ObjectMapper objectMapper;

    /**
     * Receives a raw message (ISO 8583 hex or ISO 20022 XML), transforms it to canonical.
     * The message format is auto-detected from the client's active message set type.
     *
     * Headers:
     *   X-Client-Id  – the client identifier (used to look up the active message set)
     *   X-Txn-Id     – optional correlation id (auto-generated if absent)
     */
    @PostMapping(value = "/inbound", consumes = MediaType.TEXT_PLAIN_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> inbound(
            @RequestHeader("X-Client-Id") String clientId,
            @RequestHeader(value = "X-Txn-Id", required = false) String txnId,
            @RequestBody String rawMessage) {

        String trimmed = rawMessage.trim();
        if (txnId == null || txnId.isBlank()) {
            txnId = UUID.randomUUID().toString();
        }

        Path messageSetPath = messageSetStorageService.resolveMessageSetPath(clientId);
        String messageSetType = messageSetStorageService.resolveMessageSetType(clientId);

        CanonicalTransaction canonical = transformationService.isoToCanonical(trimmed, messageSetPath, messageSetType);

        persistTransaction(txnId, clientId, messageSetType + "_TO_CANONICAL", trimmed, canonical);

        return ResponseEntity.ok(canonical);
    }

    /**
     * Receives canonical JSON, transforms it to the client-specific format (ISO 8583 hex or ISO 20022 XML).
     * The output format is determined by the client's active message set type.
     *
     * Headers:
     *   X-Client-Id  – the client identifier (used to look up the active message set)
     *   X-Txn-Id     – optional correlation id (auto-generated if absent)
     */
    @PostMapping(value = "/outbound", consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> outbound(
            @RequestHeader("X-Client-Id") String clientId,
            @RequestHeader(value = "X-Txn-Id", required = false) String txnId,
            @RequestBody CanonicalTransaction canonical) {

        if (txnId == null || txnId.isBlank()) {
            txnId = UUID.randomUUID().toString();
        }

        Path messageSetPath = messageSetStorageService.resolveMessageSetPath(clientId);
        String messageSetType = messageSetStorageService.resolveMessageSetType(clientId);

        String output = transformationService.canonicalToIso(canonical, messageSetPath, messageSetType);
        String outputKey = "ISO20022".equals(messageSetType) ? "xml" : "isoHex";

        persistTransaction(txnId, clientId, "CANONICAL_TO_" + messageSetType, output, canonical);

        return ResponseEntity.ok(Map.of(
                outputKey, output,
                "clientId", clientId,
                "txnId", txnId,
                "messageSetType", messageSetType
        ));
    }

    private void persistTransaction(String txnId, String clientId, String direction,
                                     String rawMessage, CanonicalTransaction canonical) {
        try {
            Transaction txn = new Transaction();
            txn.setTxnId(txnId);
            txn.setClientId(clientId);
            txn.setDirection(direction);
            txn.setMti(canonical.getMti());
            txn.setOriginalIsoHex(rawMessage);
            txn.setCanonicalJson(objectMapper.writeValueAsString(canonical));

            if (canonical.getCard() != null) {
                txn.setPan(canonical.getCard().getPan());
            }
            if (canonical.getTransaction() != null) {
                txn.setAmount(String.valueOf(canonical.getTransaction().getAmount()));
                txn.setCurrencyCode(canonical.getTransaction().getCurrencyCode());
            }
            if (canonical.getResponse() != null) {
                txn.setResponseCode(canonical.getResponse().getResponseCode());
            }

            transactionRepository.save(txn);
            log.info("Persisted txn={} client={} direction={}", txnId, clientId, direction);
        } catch (Exception e) {
            log.warn("Failed to persist transaction txnId={}: {}", txnId, e.getMessage());
        }
    }
}
