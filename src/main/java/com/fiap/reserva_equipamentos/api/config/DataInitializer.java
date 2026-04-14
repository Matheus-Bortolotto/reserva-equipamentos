package com.fiap.reserva_equipamentos.api.config;

import com.fiap.reserva_equipamentos.api.domain.Equipamento;
import com.fiap.reserva_equipamentos.api.repository.EquipamentoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner carregarDadosIniciais(EquipamentoRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            repository.save(criarEquipamento("Notebook Dell", true));
            repository.save(criarEquipamento("Projetor Epson", true));
            repository.save(criarEquipamento("Caixa de Som JBL", false));
        };
    }

    private Equipamento criarEquipamento(String descricao, Boolean ativo) {
        Equipamento equipamento = new Equipamento();
        equipamento.setDescricao(descricao);
        equipamento.setAtivo(ativo);
        return equipamento;
    }
}
