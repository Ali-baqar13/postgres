package com.database.postgres.specification;

import org.springframework.data.jpa.domain.Specification;
import com.database.postgres.entity.Transaction;

public class TransactionSpecification {

        public static Specification<Transaction> hasAccountId(Long accountId) {

                return (root, query, cb) -> cb.equal(root.get("accountId"), accountId);
        };

        public static Specification<Transaction> statusEquals(String status) {
                return (root, query, cb) -> cb.equal(root.get("status"), status);
        }

}