package com.database.postgres.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.database.postgres.dto.TransactionSearchRequest;
import com.database.postgres.entity.Transaction;
import com.database.postgres.repository.TransactionRepository;
import com.database.postgres.specification.TransactionSpecification;

// import com.database.postgres.specification.TransactionSpecification;
import jakarta.persistence.criteria.Predicate;

@Service
public class TransactionSearchService {

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> combinedSpecification(TransactionSearchRequest request) {
        Specification<Transaction> spec = Specification.unrestricted();
        if (request.getAccountId() != null) {
            spec = spec.and(TransactionSpecification.hasAccountId(request.getAccountId()));

        }

        if (request.getStatus() != null) {
            spec = spec.and(TransactionSpecification.statusEquals(request.getStatus()));
        }
        return transactionRepository.findAll(spec);

        // for understad=ding purpose idividuals:

        // public List<Transaction> searchTransactions(TransactionSearchRequest request)
        // {

        // Specification<Transaction> spec =
        // TransactionSpecification.hasAccountId(request.getAccountId());

        // return transactionRepository.findAll(spec);

        // }

        // public List<Transaction> statusTransactionFilter(TransactionSearchRequest
        // request) {
        // Specification<Transaction> spec =
        // TransactionSpecification.statusEquals(request.getStatus());
        // return transactionRepository.findAll(spec);
        // }
        // Specification<Transaction> hasAccountIdSpec =
        // TransactionSpecification.hasAccountId(request.getAccountId());
        // Specification<Transaction> statusSpec =
        // TransactionSpecification.statusEquals(request.getStatus());
        // Specification<Transaction> combinedSpec = hasAccountIdSpec.and(statusSpec);
    }

}
