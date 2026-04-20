package com.example.catalogo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.catalogo.dto.CategoriaRequestDTO;
import com.example.catalogo.dto.CategoriaResponseDTO;
import com.example.catalogo.model.Categoria;
import com.example.catalogo.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public CategoriaResponseDTO salvar(CategoriaRequestDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());
        categoria = repository.save(categoria);
        return new CategoriaResponseDTO(categoria);
    }

    public Page<CategoriaResponseDTO> listarPaginado(String nomeBusca, Pageable pageable) {
        if (nomeBusca != null && !nomeBusca.isBlank()) {
            return repository.findByNomeContainingIgnoreCase(nomeBusca, pageable)
                    .map(CategoriaResponseDTO::new);
        }
        return repository.findAll(pageable).map(CategoriaResponseDTO::new);
    }
}