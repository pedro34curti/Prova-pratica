package br.com.senai.chamados.dto;

import br.com.senai.chamados.entity.Prioridade;
import br.com.senai.chamados.entity.StatusChamado;
import java.time.LocalDateTime;

public record ChamadoResponse(
    Long id,
    String titulo,
    String descricao,
    String local,
    Prioridade prioridade,
    StatusChamado status,
    LocalDateTime dataAbertura,
    Long categoriaId,
    String categoriaNome
) {
}
