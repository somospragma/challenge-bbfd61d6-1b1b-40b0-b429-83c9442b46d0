package com.pragma.paymentsystem.domain.model;

import java.time.LocalDateTime;

public class PaymentEvent {
    private Long id;
    private String transactionId;
    private LocalDateTime timestamp;
    private String status;

    public PaymentEvent() {}

    public PaymentEvent(Long id, String transactionId, LocalDateTime timestamp, String status) {
        this.id = id;
        this.transactionId = transactionId;
        this.timestamp = timestamp;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}