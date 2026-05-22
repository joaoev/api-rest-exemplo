package com.joaoev.apirestexemplo.controller;

import com.joaoev.apirestexemplo.domain.Projeto;
import com.joaoev.apirestexemplo.dtos.RequestProjeto;
import com.joaoev.apirestexemplo.services.IProjetoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    private final IProjetoService projetoService;

    public ProjetoController(IProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @GetMapping
    public ResponseEntity<List<Projeto>> listarTodos() {
        List<Projeto> projetos = projetoService.listar();
        return ResponseEntity.ok(projetos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Projeto> buscarPorId(@PathVariable UUID id) {
        Projeto projeto = projetoService.buscar(id);
        return ResponseEntity.ok(projeto);
    }

    @PostMapping
    public ResponseEntity<Projeto> inserir(@RequestBody RequestProjeto request) {
        Projeto projeto = new Projeto();
        projeto.setNome(request.getNome());
        projeto.setDescricao(request.getDescricao());

        Projeto salvo = projetoService.salvar(projeto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Projeto> atualizar(@PathVariable UUID id, @RequestBody RequestProjeto request) {
        Projeto projeto = projetoService.buscar(id);
        projeto.setNome(request.getNome());
        projeto.setDescricao(request.getDescricao());

        Projeto atualizado = projetoService.salvar(projeto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable UUID id) {
        projetoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
