package com.example.chamados.controller;

import com.example.chamados.domain.cadastrar.cadastrarChamado;
import com.example.chamados.service.chamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")

public class chamadosController {

    private final chamadoService chamadoService;

    public chamadosController(chamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }
    @PostMapping
    public ResponseEntity<cadastrarChamado> cadastrar(@Valid @RequestBody cadastrarChamado chamados) {
        cadastrarChamado salvo = chamadoService.cadastrar(chamados);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
    @GetMapping
    public List<cadastrarChamado> listar() {
        return chamadoService.listar();
    }
    @GetMapping("/{id}")
    public ResponseEntity<cadastrarChamado> buscarPorId(@PathVariable Long id) {
        return chamadoService.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<cadastrarChamado> atualizar(@PathVariable Long id, @Valid @RequestBody cadastrarChamado chamados) {
        return chamadoService.atualizar(id, chamados).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!chamadoService.excluir(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}