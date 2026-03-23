package com.example.rewards.service;

import com.example.rewards.event.RewardEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @EventListener
    public void handleReward(RewardEvent event) {

        System.out.println(
                "Customer " + event.getCustomerId() +
                        " earned " + event.getPoints() + " points"
        );
    }
}
