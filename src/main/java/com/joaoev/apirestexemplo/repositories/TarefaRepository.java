package com.joaoev.apirestexemplo.repositories;

import com.joaoev.apirestexemplo.domain.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, UUID> {
    List<Tarefa> findByProjetoId(UUID projetoId);
}
