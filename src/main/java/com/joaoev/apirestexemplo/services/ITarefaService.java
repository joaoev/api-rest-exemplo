package com.joaoev.apirestexemplo.services;

import com.joaoev.apirestexemplo.domain.Tarefa;

import java.util.List;
import java.util.UUID;

public interface ITarefaService {
    List<Tarefa> listar();
    List<Tarefa> listarPorProjeto(UUID projetoId);
    Tarefa buscar(UUID id);
    Tarefa salvar(Tarefa tarefa);
    void excluir(UUID id);
}
