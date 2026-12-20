package com.example.transactionservice.dto;

import java.math.BigDecimal;

public class TransferResponse {
    private String status;
    private String message;
    private Long sourceAccountId;
    private Long targetAccountId;
    private BigDecimal amount;

    public TransferResponse() {}

    public TransferResponse(String status, String message,
                            Long sourceAccountId, Long targetAccountId, BigDecimal amount) {
        this.status = status;
        this.message = message;
        this.sourceAccountId = sourceAccountId;
        this.targetAccountId = targetAccountId;
        this.amount = amount;
    }

    // getters & setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getSourceAccountId() { return sourceAccountId; }
    public void setSourceAccountId(Long sourceAccountId) { this.sourceAccountId = sourceAccountId; }

    public Long getTargetAccountId() { return targetAccountId; }
    public void setTargetAccountId(Long targetAccountId) { this.targetAccountId = targetAccountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}