package com.endava.xelerator.txn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "client_message_set", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"clientId", "version"})
})
public class ClientMessageSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String clientId;

    @Column(nullable = false)
    private String version;

    @Column
    private String description;

    @Column(nullable = false, columnDefinition = "VARCHAR(255) DEFAULT 'ISO8583'")
    private String messageSetType = "ISO8583";

    @Column(nullable = false, columnDefinition = "LONGVARBINARY")
    private byte[] zipContent;

    @Column
    private String storagePath;

    @Column(nullable = false)
    private boolean active = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column
    private LocalDateTime updatedAt;
}
