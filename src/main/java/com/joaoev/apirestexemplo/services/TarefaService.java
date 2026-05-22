package com.joaoev.apirestexemplo.services;

import com.joaoev.apirestexemplo.domain.Tarefa;
import com.joaoev.apirestexemplo.exceptions.ResourceNotFoundException;
import com.joaoev.apirestexemplo.repositories.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TarefaService implements ITarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @Override
    public List<Tarefa> listar() {
        return tarefaRepository.findAll();
    }

    @Override
    public List<Tarefa> listarPorProjeto(UUID projetoId) {
        return tarefaRepository.findByProjetoId(projetoId);
    }

    @Override
    public Tarefa buscar(UUID id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa", id));
    }

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    @Override
    public void excluir(UUID id) {
        if (!tarefaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tarefa", id);
        }
        tarefaRepository.deleteById(id);
    }
}
