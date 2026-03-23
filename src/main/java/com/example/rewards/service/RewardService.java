package com.example.rewards.service;

import com.example.rewards.entity.Transaction;
import com.example.rewards.event.RewardEvent;
import com.example.rewards.event.TransactionEvent;
import com.example.rewards.exception.TransactionProcessingException;
import com.example.rewards.repository.TransactionRepository;
import com.example.rewards.util.RewardCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class RewardService {

    @Autowired
    private ApplicationEventPublisher publisher;
    @Autowired
    private TransactionRepository repository;

    @Async
    @EventListener
    public void handleTransaction(TransactionEvent event) {

        try {
            System.out.println("Reward Service Processing");

            if (event.getAmount() > 5000) {
                throw new RuntimeException("Failure");
            }

            int points = RewardCalculator.calculate(event.getAmount());

            publisher.publishEvent(
                    new RewardEvent(event.getCustomerId(), points)
            );
            Transaction transaction = new Transaction();
            transaction.setCustomerId(event.getCustomerId());
            transaction.setAmount(event.getAmount());
            transaction.setPoints(points);

            repository.save(transaction);

        } catch (Exception e) {
            System.out.println("Compensation triggered for customer: "
                    + event.getCustomerId());
            throw new TransactionProcessingException("Reward calculation failed");
        }
    }
}