package com.austin.desafio_tecnico.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class statistics {

    private Long count;

    private double sun;

    private double avg;

    private double min ;

    private  double max;

}
