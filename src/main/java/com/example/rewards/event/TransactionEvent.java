package com.example.rewards.event;

public class TransactionEvent {
    private Long customerId;
    private Double amount;

    public TransactionEvent(Long customerId, Double amount) {
        this.customerId = customerId;
        this.amount = amount;
    }

    public Long getCustomerId() { return customerId; }
    public Double getAmount() { return amount; }
}
