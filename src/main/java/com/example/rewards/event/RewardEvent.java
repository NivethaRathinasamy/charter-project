package com.example.rewards.event;

public class RewardEvent {
    private Long customerId;
    private int points;

    public RewardEvent(Long customerId, int points) {
        this.customerId = customerId;
        this.points = points;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
// getters
}