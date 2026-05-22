package com.joaoev.apirestexemplo.controller;

import com.joaoev.apirestexemplo.domain.Projeto;
import com.joaoev.apirestexemplo.domain.Status;
import com.joaoev.apirestexemplo.domain.Tarefa;
import com.joaoev.apirestexemplo.dtos.RequestTarefa;
import com.joaoev.apirestexemplo.services.IProjetoService;
import com.joaoev.apirestexemplo.services.ITarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
public class TarefaController {

    private final ITarefaService tarefaService;
    private final IProjetoService projetoService;

    public TarefaController(ITarefaService tarefaService, IProjetoService projetoService) {
        this.tarefaService = tarefaService;
        this.projetoService = projetoService;
    }

    @GetMapping("/projetos/{projetoId}/tarefas")
    public ResponseEntity<List<Tarefa>> listarPorProjeto(@PathVariable UUID projetoId) {
        // Valida que o projeto existe antes de buscar tarefas
        projetoService.buscar(projetoId);
        List<Tarefa> tarefas = tarefaService.listarPorProjeto(projetoId);
        return ResponseEntity.ok(tarefas);
    }

    @PostMapping("/projetos/{projetoId}/tarefas")
    public ResponseEntity<Tarefa> inserir(@PathVariable UUID projetoId, @RequestBody RequestTarefa request) {
        Projeto projeto = projetoService.buscar(projetoId);

        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(request.getTitulo());
        tarefa.setStatus(request.getStatus() != null ? request.getStatus() : Status.PENDENTE);
        tarefa.setProjeto(projeto);

        Tarefa salva = tarefaService.salvar(tarefa);

        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/tarefas/{id}")
                .buildAndExpand(salva.getId())
                .toUri();

        return ResponseEntity.created(location).body(salva);
    }

    @GetMapping("/tarefas/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable UUID id) {
        Tarefa tarefa = tarefaService.buscar(id);
        return ResponseEntity.ok(tarefa);
    }

    @PutMapping("/tarefas/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable UUID id, @RequestBody RequestTarefa request) {
        Tarefa tarefa = tarefaService.buscar(id);
        tarefa.setTitulo(request.getTitulo());
        if (request.getStatus() != null) {
            tarefa.setStatus(request.getStatus());
        }

        Tarefa atualizada = tarefaService.salvar(tarefa);
        return ResponseEntity.ok(atualizada);
    }

    @DeleteMapping("/tarefas/{id}")
    public ResponseEntity<Void> excluir(@PathVariable UUID id) {
        tarefaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
