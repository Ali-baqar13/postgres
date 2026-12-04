package com.database.postgres.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.database.postgres.dto.TransactionSearchRequest;
import com.database.postgres.entity.Transaction;
import com.database.postgres.repository.TransactionRepository;

import jakarta.persistence.criteria.Predicate;

@Service 
public class TransactionSearchService {

    @Autowired 
    private TransactionRepository transactionRepository;

    public List<Transaction> searchTransactions(TransactionSearchRequest request) {

        Specification<Transaction> spec = TransactionSpecification.hasAccountId(request)
        return transactionRepository.findAll(spec);
    }
    
}
