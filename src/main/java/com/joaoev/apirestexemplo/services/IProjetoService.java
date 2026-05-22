package com.joaoev.apirestexemplo.services;

import com.joaoev.apirestexemplo.domain.Projeto;

import java.util.List;
import java.util.UUID;

public interface IProjetoService {
    List<Projeto> listar();
    Projeto buscar(UUID id);
    Projeto salvar(Projeto projeto);
    void excluir(UUID id);
}
