package com.fiap.reserva_equipamentos.api.controller;

import com.fiap.reserva_equipamentos.api.domain.Equipamento;
import com.fiap.reserva_equipamentos.api.service.EquipamentoService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {
    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    @Operation(summary = "Listar todos os equipamentos")
    @GetMapping("/todos")
    public List<Equipamento> listarTodos() {
        return service.listarTodos();
    }

    @Operation(summary = "Listar equipamentos ativos")
    @GetMapping("/ativos")
    public List<Equipamento> ativos() {
        return service.listarAtivos();
    }

    @Operation(summary = "Buscar equipamentos por descrição")
    @GetMapping
    public List<Equipamento> buscar(@RequestParam(required = false, defaultValue = "") String q) {
        if (q.isBlank()) {
            return service.listarTodos();
        }
        return service.buscar(q);
    }

    @Operation(summary = "Buscar equipamento por ID")
    @GetMapping("/{id}")
    public Equipamento buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Cadastrar equipamento")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipamento criar(@Valid @RequestBody Equipamento equipamento) {
        return service.criar(equipamento);
    }

    @Operation(summary = "Atualizar equipamento")
    @PutMapping("/{id}")
    public Equipamento atualizar(@PathVariable Long id, @Valid @RequestBody Equipamento equipamento) {
        return service.atualizar(id, equipamento);
    }

    @Operation(summary = "Excluir equipamento")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
