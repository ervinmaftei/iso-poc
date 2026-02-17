package com.endava.xelerator.txn.service;

import com.endava.xelerator.txn.entity.ClientMessageSet;
import com.endava.xelerator.txn.repository.ClientMessageSetRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Slf4j
@Service
public class MessageSetStorageService {

    private final ClientMessageSetRepository repository;
    private final Path storageRoot;

    public MessageSetStorageService(
            ClientMessageSetRepository repository,
            @Value("${message-set.storage-root:./message-sets}") String storageRoot) {
        this.repository = repository;
        this.storageRoot = Path.of(storageRoot).toAbsolutePath().normalize();
    }

    @Transactional
    public ClientMessageSet registerMessageSet(String clientId, String version,
                                                String description, String messageSetType,
                                                byte[] zipBytes) {
        Optional<ClientMessageSet> existing = repository.findByClientIdAndVersion(clientId, version);
        if (existing.isPresent()) {
            ClientMessageSet entity = existing.get();
            entity.setZipContent(zipBytes);
            entity.setDescription(description);
            entity.setMessageSetType(messageSetType != null ? messageSetType : "ISO8583");
            entity.setUpdatedAt(LocalDateTime.now());
            log.info("Updated message set in DB for client={} version={} type={}", clientId, version, messageSetType);
            return repository.save(entity);
        }

        ClientMessageSet entity = new ClientMessageSet();
        entity.setClientId(clientId);
        entity.setVersion(version);
        entity.setDescription(description);
        entity.setMessageSetType(messageSetType != null ? messageSetType : "ISO8583");
        entity.setZipContent(zipBytes);
        entity.setActive(false);

        log.info("Stored message set in DB for client={} version={} type={}", clientId, version, messageSetType);
        return repository.save(entity);
    }

    @Transactional
    public void activateVersion(String clientId, String version) throws IOException {
        ClientMessageSet target = repository.findByClientIdAndVersion(clientId, version)
                .orElseThrow(() -> new IllegalStateException(
                        "No message set found for client=" + clientId + " version=" + version));

        // Deactivate all versions for this client
        List<ClientMessageSet> allForClient = repository.findByClientId(clientId);
        for (ClientMessageSet ms : allForClient) {
            ms.setActive(false);
            ms.setStoragePath(null);
            ms.setUpdatedAt(LocalDateTime.now());
        }

        // Extract the ZIP from DB to local storage
        Path clientPath = resolveClientPath(clientId, version);
        byte[] zipData = target.getZipContent();
        log.info("ZIP content from DB: {} bytes for client={} version={}",
                zipData != null ? zipData.length : "NULL", clientId, version);
        if (zipData == null || zipData.length == 0) {
            throw new IOException("ZIP content is empty in DB for client=" + clientId + " version=" + version);
        }
        extractZip(zipData, clientPath);

        // Mark as active with the local storage path
        target.setActive(true);
        target.setStoragePath(clientPath.toString());
        target.setUpdatedAt(LocalDateTime.now());

        repository.saveAll(allForClient);
        log.info("Activated version={} for client={}, extracted to {}", version, clientId, clientPath);
    }

    public Optional<ClientMessageSet> getActiveMessageSet(String clientId) {
        return repository.findByClientIdAndActiveTrue(clientId);
    }

    public List<ClientMessageSet> getAllMessageSets() {
        return repository.findAll();
    }

    public List<ClientMessageSet> getMessageSetsForClient(String clientId) {
        return repository.findByClientId(clientId);
    }

    /**
     * Returns the root storage path for the active message set of the given client.
     * The transformer uses this path to locate templates and XSD schemas.
     */
    public Path resolveMessageSetPath(String clientId) {
        Optional<ClientMessageSet> active = getActiveMessageSet(clientId);
        if (active.isEmpty()) {
            throw new IllegalStateException("No active message set found for client: " + clientId);
        }
        return Path.of(active.get().getStoragePath());
    }

    /**
     * Returns the message set type (ISO8583 or ISO20022) for the given client's active message set.
     */
    public String resolveMessageSetType(String clientId) {
        Optional<ClientMessageSet> active = getActiveMessageSet(clientId);
        if (active.isEmpty()) {
            throw new IllegalStateException("No active message set found for client: " + clientId);
        }
        return active.get().getMessageSetType();
    }

    private Path resolveClientPath(String clientId, String version) {
        return storageRoot.resolve(clientId).resolve(version);
    }

    private void extractZip(byte[] zipBytes, Path targetDir) throws IOException {
        Files.createDirectories(targetDir);
        int fileCount = 0;
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                log.debug("ZIP entry: name={} dir={} size={}", entry.getName(), entry.isDirectory(), entry.getSize());
                Path entryPath = targetDir.resolve(entry.getName()).normalize();
                if (!entryPath.startsWith(targetDir)) {
                    throw new IOException("Zip entry outside target dir: " + entry.getName());
                }
                if (entry.isDirectory()) {
                    Files.createDirectories(entryPath);
                } else {
                    Files.createDirectories(entryPath.getParent());
                    Files.copy(zis, entryPath, StandardCopyOption.REPLACE_EXISTING);
                    fileCount++;
                    log.debug("Extracted file: {}", entryPath);
                }
                zis.closeEntry();
            }
        }
        log.info("Extracted {} files from ZIP to {}", fileCount, targetDir);
    }
}
