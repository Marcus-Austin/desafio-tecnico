package com.austin.desafio_tecnico.mapper;

import org.springframework.stereotype.Component;

import com.austin.desafio_tecnico.dto.TransactionDto;
import com.austin.desafio_tecnico.model.Transaction;

@Component
public class TransactionMapper {

    public Transaction tomodel(TransactionDto transactionDto){ 
    Transaction transaction = Transaction
    .builder()
    .value(transactionDto.value())
    .data(transactionDto.data())
    .build();

    return transaction;
    }
}
