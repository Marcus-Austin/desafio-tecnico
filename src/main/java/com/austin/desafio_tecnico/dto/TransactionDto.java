
package com.austin.desafio_tecnico.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransactionDto (BigDecimal value, OffsetDateTime data){

}
