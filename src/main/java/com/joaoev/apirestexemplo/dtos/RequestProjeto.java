package com.joaoev.apirestexemplo.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestProjeto {
    private String nome;
    private String descricao;
}
