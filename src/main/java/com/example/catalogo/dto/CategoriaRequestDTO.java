package com.example.catalogo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Objeto para recebimento de dados de cadastro de Categoria")
public record CategoriaRequestDTO(
        @Schema(description = "Nome da categoria", example = "Eletrônicos")
        @NotBlank(message = "O nome da categoria é obrigatório e não pode ser vazio")
        String nome
) {}