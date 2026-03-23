package com.example.rewards.controller;

import com.example.rewards.model.TransactionRequest;
import com.example.rewards.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public String create(@RequestBody TransactionRequest request) {
        service.processTransaction(request);
        return "Transaction processed";
    }
}
