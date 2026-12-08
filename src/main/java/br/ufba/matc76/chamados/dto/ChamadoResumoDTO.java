package br.ufba.matc76.chamados.dto;

public record ChamadoResumoDTO(
        long abertos,
        long emAndamento,
        long resolvidos,
        long total
) {
}
