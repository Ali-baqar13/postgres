package com.database.postgres.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionSearchRequest {

    private Long accountId;
    private String status;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    
}
