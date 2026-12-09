package br.com.senai.chamados.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
    @NotBlank String nome,
    @NotBlank String descricao
) {
}
