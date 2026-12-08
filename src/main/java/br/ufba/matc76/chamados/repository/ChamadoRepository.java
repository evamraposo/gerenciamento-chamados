package br.ufba.matc76.chamados.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.ufba.matc76.chamados.model.*;

import java.util.List;

@Repository
public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    
    List<Chamado> findBySetorIgnoreCase(String setor);

    List<Chamado> findByPrioridade(Prioridade prioridade);

    List<Chamado> findByTituloContainingIgnoreCase(String texto);

    List<Chamado> findByPrioridadeAndStatusNot(
            Prioridade prioridade,
            Status status
    );

    long countByStatus(Status status);
    
}