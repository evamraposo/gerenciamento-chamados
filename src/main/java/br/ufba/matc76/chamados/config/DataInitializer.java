package br.ufba.matc76.chamados.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;

import br.ufba.matc76.chamados.model.Chamado;
import br.ufba.matc76.chamados.model.Prioridade;
import br.ufba.matc76.chamados.model.Status;
import br.ufba.matc76.chamados.repository.ChamadoRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner carregarChamados(ChamadoRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                repository.save(new Chamado("Impressora não funciona",
                        "Maria Silva", "Financeiro",
                        Prioridade.ALTA, Status.ABERTO));

                repository.save(new Chamado("Computador lento",
                        "João Santos", "RH",
                        Prioridade.MEDIA, Status.EM_ANDAMENTO));

                repository.save(new Chamado("Problema no acesso ao sistema",
                        "Ana Costa", "Financeiro",
                        Prioridade.ALTA, Status.EM_ANDAMENTO));

                repository.save(new Chamado("Solicitação de novo monitor",
                        "Pedro Lima", "TI",
                        Prioridade.BAIXA, Status.ABERTO));

                repository.save(new Chamado("Internet sem conexão",
                        "Carla Souza", "Marketing",
                        Prioridade.ALTA, Status.RESOLVIDO));

                repository.save(new Chamado("Erro no e-mail corporativo",
                        "Lucas Alves", "RH",
                        Prioridade.MEDIA, Status.ABERTO));

                repository.save(new Chamado("Teclado com defeito",
                        "Fernanda Rocha", "Financeiro",
                        Prioridade.BAIXA, Status.RESOLVIDO));

                repository.save(new Chamado("Sistema apresentando erro",
                        "Rafael Oliveira", "Vendas",
                        Prioridade.ALTA, Status.ABERTO));

                repository.save(new Chamado("Instalação de software",
                        "Juliana Martins", "TI",
                        Prioridade.MEDIA, Status.EM_ANDAMENTO));

                repository.save(new Chamado("Configuração de impressora",
                        "Bruno Ferreira", "Marketing",
                        Prioridade.BAIXA, Status.RESOLVIDO));
            }
        };
    }
}