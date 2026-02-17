package com.endava.xelerator.txn.controller;

import com.endava.xelerator.txn.entity.ClientMessageSet;
import com.endava.xelerator.txn.service.MessageSetStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/message-sets")
@RequiredArgsConstructor
public class MessageSetController {

    private final MessageSetStorageService storageService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadMessageSet(
            @RequestParam("clientId") String clientId,
            @RequestParam("version") String version,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "messageSetType", defaultValue = "ISO8583") String messageSetType,
            @RequestParam("file") MultipartFile file) {
        try {
            ClientMessageSet saved = storageService.registerMessageSet(
                    clientId, version, description, messageSetType, file.getBytes());
            return ResponseEntity.ok(Map.of(
                    "id", saved.getId(),
                    "clientId", saved.getClientId(),
                    "version", saved.getVersion(),
                    "messageSetType", saved.getMessageSetType(),
                    "active", saved.isActive(),
                    "message", "Stored in DB. Call PUT /{clientId}/activate/{version} to extract and activate."
            ));
        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to read ZIP file: " + e.getMessage()));
        }
    }

    @PutMapping("/{clientId}/activate/{version}")
    public ResponseEntity<?> activateVersion(
            @PathVariable String clientId,
            @PathVariable String version) {
        try {
            storageService.activateVersion(clientId, version);
            return ResponseEntity.ok(Map.of(
                    "clientId", clientId,
                    "activeVersion", version,
                    "message", "ZIP extracted and version activated."
            ));
        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to extract ZIP: " + e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<ClientMessageSet>> listAll() {
        return ResponseEntity.ok(storageService.getAllMessageSets());
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<List<ClientMessageSet>> listForClient(@PathVariable String clientId) {
        return ResponseEntity.ok(storageService.getMessageSetsForClient(clientId));
    }

    @GetMapping("/{clientId}/active")
    public ResponseEntity<?> getActive(@PathVariable String clientId) {
        return storageService.getActiveMessageSet(clientId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
