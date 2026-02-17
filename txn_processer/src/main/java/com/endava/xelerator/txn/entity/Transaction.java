package com.endava.xelerator.txn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String txnId;

    @Column(nullable = false)
    private String clientId;

    @Column
    private String mti;

    @Column
    private String direction;

    @Column
    private String pan;

    @Column
    private String amount;

    @Column
    private String currencyCode;

    @Column
    private String responseCode;

    @Column(length = 10000)
    private String originalIsoHex;

    @Column(columnDefinition = "CLOB")
    private String canonicalJson;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
