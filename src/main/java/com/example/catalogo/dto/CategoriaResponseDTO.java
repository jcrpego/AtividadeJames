package com.example.catalogo.dto;

import com.example.catalogo.model.Categoria;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objeto de resposta com os dados da Categoria")
public record CategoriaResponseDTO(
        @Schema(description = "ID único da categoria", example = "1")
        Long id,
        @Schema(description = "Nome da categoria", example = "Eletrônicos")
        String nome
) {
    public CategoriaResponseDTO(Categoria categoria) {
        this(categoria.getId(), categoria.getNome());
    }
}