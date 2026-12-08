package br.ufba.matc76.chamados.controller;

import br.ufba.matc76.chamados.model.Chamado;
import br.ufba.matc76.chamados.model.Prioridade;
import br.ufba.matc76.chamados.model.Status;

import br.ufba.matc76.chamados.repository.ChamadoRepository;

import br.ufba.matc76.chamados.dto.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import java.net.URI;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    // Listar todos os chamados
    @GetMapping
    public List<ChamadoResponseDTO> listarTodos() {
        return repository.findAll().stream().map(ChamadoResponseDTO::de).toList();
    }

    // Consultar chamado por ID
    @GetMapping("/{id}")
    public ChamadoResponseDTO buscarPorId(@PathVariable Long id) {

        Chamado chamado = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Chamado não encontrado"));

    return ChamadoResponseDTO.de(chamado);
    }

    // Filtrar por setor
    @GetMapping("/setor")
    public List<ChamadoResponseDTO> filtrarPorSetor(@RequestParam String setor) {

        
    List<Chamado> chamados = repository.findBySetorIgnoreCase(setor);

    if (chamados.isEmpty()) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Nenhum chamado encontrado para esse setor ou setor inexistente.");
    }

    return chamados.stream()
        .map(ChamadoResponseDTO::de)
        .toList();
        
    }

    // Filtrar por prioridade
    @GetMapping("/prioridade")
    public List<ChamadoResponseDTO> filtrarPorPrioridade(@RequestParam String prioridade) {

        Prioridade nivel = Prioridade.valueOf(prioridade.toUpperCase());

        return repository.findByPrioridade(nivel)
            .stream()
            .map(ChamadoResponseDTO::de)
            .toList();
    }

    // Buscar pelo título
    @GetMapping("/busca")
    public List<ChamadoResponseDTO> buscarPorTitulo(@RequestParam String texto) {

        return repository.findByTituloContainingIgnoreCase(texto).stream().map(ChamadoResponseDTO::de).toList();
    }

    // Listar chamados de alta prioridade ainda não resolvidos
    @GetMapping("/criticos")
    public List<ChamadoResponseDTO> listarCriticos() {

        return repository.findByPrioridadeAndStatusNot(
            Prioridade.ALTA,
            Status.RESOLVIDO
                ).stream()
                 .map(ChamadoResponseDTO::de)
                 .toList();
    }

    // Resumo dos chamados por status
    @GetMapping("/resumo")
    public ChamadoResumoDTO resumo() {

    long abertos = repository.countByStatus(Status.ABERTO);
    long emAndamento = repository.countByStatus(Status.EM_ANDAMENTO);
    long resolvidos = repository.countByStatus(Status.RESOLVIDO);

    long total = repository.count();

    return new ChamadoResumoDTO(
        abertos,
        emAndamento,
        resolvidos,
        total
    );
    }


    // Cadastrar novo chamado
    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> cadastrar(@Valid
            @RequestBody ChamadoRequestDTO dto) {

        Chamado salvo = repository.save(new Chamado(dto.titulo(), dto.solicitante(), dto.setor(), dto.prioridade(), dto.status()));
        return ResponseEntity.created(URI.create("/chamados/" + salvo.getId()))
                .body(ChamadoResponseDTO.de(salvo));
    }

    // Atualizar chamado
    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> atualizar(
        @PathVariable Long id,
        @Valid @RequestBody ChamadoRequestDTO dto) {

        Chamado chamado = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Chamado não encontrado"));

        chamado.setTitulo(dto.titulo());
        chamado.setSolicitante(dto.solicitante());
        chamado.setSetor(dto.setor());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());

        Chamado atualizado = repository.save(chamado);

        return ResponseEntity.ok(ChamadoResponseDTO.de(atualizado));
    }

    // Excluir chamado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        Chamado chamado = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Chamado não encontrado"));

        repository.delete(chamado);

        return ResponseEntity.noContent().build();
    }
}

