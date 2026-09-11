package com.bank.producer.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class TransferMessage {

    private UUID id;
    private Long debitAccountId;
    private Long creditAccountId;
    private BigDecimal amount;

    public TransferMessage() {
    }

    public TransferMessage(UUID id, Long debitAccountId, Long creditAccountId, BigDecimal amount) {
        this.id = id;
        this.debitAccountId = debitAccountId;
        this.creditAccountId = creditAccountId;
        this.amount = amount;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Long getDebitAccountId() {
        return debitAccountId;
    }

    public void setDebitAccountId(Long debitAccountId) {
        this.debitAccountId = debitAccountId;
    }

    public Long getCreditAccountId() {
        return creditAccountId;
    }

    public void setCreditAccountId(Long creditAccountId) {
        this.creditAccountId = creditAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
