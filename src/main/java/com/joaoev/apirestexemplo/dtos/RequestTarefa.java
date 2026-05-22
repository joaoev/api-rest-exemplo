package com.joaoev.apirestexemplo.dtos;

import com.joaoev.apirestexemplo.domain.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestTarefa {
    private String titulo;
    private Status status;
}
