package com.database.postgres.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.database.postgres.dto.TransactionSearchRequest;
import com.database.postgres.entity.Transaction;
import com.database.postgres.services.TransactionSearchService;

@RestController 
@RequestMapping("/transaction")
public class TransactionSearch {

    @Autowired
    private TransactionSearchService transactionSearchService;

    @GetMapping("/filter")
    public ResponseEntity<List<Transaction>> searchTransactions(@ModelAttribute TransactionSearchRequest request) {
        return ResponseEntity.ok(transactionSearchService.searchTransactions(request));
    }
    

}
