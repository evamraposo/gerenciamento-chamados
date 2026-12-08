package br.ufba.matc76.chamados.dto;

import br.ufba.matc76.chamados.model.Status;
import br.ufba.matc76.chamados.model.Prioridade;

public record ChamadoRequestDTO(
        String titulo,
        String solicitante,
        String setor,
        Prioridade prioridade,
        Status status
) {
}
