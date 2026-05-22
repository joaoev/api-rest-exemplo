package com.joaoev.apirestexemplo.services;

import com.joaoev.apirestexemplo.domain.Projeto;
import com.joaoev.apirestexemplo.exceptions.ResourceNotFoundException;
import com.joaoev.apirestexemplo.repositories.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProjetoService implements IProjetoService {

    private final ProjetoRepository projetoRepository;

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    @Override
    public List<Projeto> listar() {
        return projetoRepository.findAll();
    }

    @Override
    public Projeto buscar(UUID id) {
        return projetoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Projeto", id));
    }

    @Override
    public Projeto salvar(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    @Override
    public void excluir(UUID id) {
        if (!projetoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Projeto", id);
        }
        projetoRepository.deleteById(id);
    }
}
