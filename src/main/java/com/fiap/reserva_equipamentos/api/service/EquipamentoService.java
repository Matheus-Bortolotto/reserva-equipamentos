package com.fiap.reserva_equipamentos.api.service;

import com.fiap.reserva_equipamentos.api.domain.Equipamento;
import com.fiap.reserva_equipamentos.api.repository.EquipamentoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EquipamentoService {
    private final EquipamentoRepository repo;

    public EquipamentoService(EquipamentoRepository repo) {
        this.repo = repo;
    }

    public List<Equipamento> listarTodos() {
        return repo.findAll();
    }

    public List<Equipamento> listarAtivos() {
        return repo.findByAtivoTrue();
    }

    public Equipamento buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipamento não encontrado"));
    }

    public List<Equipamento> buscar(String termo) {
        return repo.findByDescricaoContainingIgnoreCase(termo);
    }

    public Equipamento criar(Equipamento equipamento) {
        equipamento.setId(null);
        if (equipamento.getAtivo() == null) {
            equipamento.setAtivo(true);
        }
        return repo.save(equipamento);
    }

    public Equipamento atualizar(Long id, Equipamento dadosAtualizados) {
        Equipamento equipamento = buscarPorId(id);
        equipamento.setDescricao(dadosAtualizados.getDescricao());
        equipamento.setAtivo(dadosAtualizados.getAtivo() == null ? equipamento.getAtivo() : dadosAtualizados.getAtivo());
        return repo.save(equipamento);
    }

    public void excluir(Long id) {
        Equipamento equipamento = buscarPorId(id);
        repo.delete(equipamento);
    }
}
