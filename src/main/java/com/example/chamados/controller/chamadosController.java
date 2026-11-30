package com.example.chamados.controller;

import com.example.chamados.domain.cadastrar.cadastrarChamado;
import com.example.chamados.repository.chamadoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;

@RestController
@RequestMapping("/")
public class chamadosController {

    private final chamadoRepository chamadoRepository;

    public chamadosController(chamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    @PostMapping
    public ResponseEntity<cadastrarChamado> cadastrar(@Valid @RequestBody cadastrarChamado chamados) {
        cadastrarChamado salvo = chamadoRepository.save(chamados);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping("/{id}")
    public List<cadastrarChamado> listar() {
        return chamadoRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!chamadoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        chamadoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}