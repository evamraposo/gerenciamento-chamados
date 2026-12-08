package br.ufba.matc76.chamados.dto;

import br.ufba.matc76.chamados.model.*;


public record ChamadoResponseDTO(
        Long id,
        String titulo,
        String solicitante,
        String setor,
        Prioridade prioridade,
        Status status
) {
        public static ChamadoResponseDTO de(Chamado chamado) {
        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getSolicitante(),
                chamado.getSetor(),
                chamado.getPrioridade(),
                chamado.getStatus()
        );
    }
}
