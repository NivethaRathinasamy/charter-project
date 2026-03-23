package com.example.rewards.service;

import com.example.rewards.event.TransactionEvent;
import com.example.rewards.exception.TransactionProcessingException;
import com.example.rewards.model.TransactionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private ApplicationEventPublisher publisher;

    public void processTransaction(TransactionRequest request) {

        if (request.getAmount() <= 0) {
            throw new TransactionProcessingException("Invalid amount");
        }

        System.out.println("Transaction Event Published");

        publisher.publishEvent(
                new TransactionEvent(
                        request.getCustomerId(),
                        request.getAmount()
                )
        );
    }
}

