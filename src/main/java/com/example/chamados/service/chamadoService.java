package com.example.chamados.service;

import com.example.chamados.domain.cadastrar.cadastrarChamado;
import com.example.chamados.repository.chamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class chamadoService {
    private final chamadoRepository chamadoRepository;

    public chamadoService(chamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    public cadastrarChamado cadastrar(cadastrarChamado chamados) {
        return chamadoRepository.save(chamados);
    }

    public List<cadastrarChamado> listar() {
        return chamadoRepository.findAll();
    }

    public Optional<cadastrarChamado> buscarPorId(Long id) {
        return chamadoRepository.findById(id);
    }

    public Optional<cadastrarChamado> atualizar(Long id, cadastrarChamado dadosNovos) {
        return chamadoRepository.findById(id)
                .map(existente -> {
                    existente.setNomeSolicitante(dadosNovos.getNomeSolicitante());
                    existente.setTitulo(dadosNovos.getTitulo());
                    existente.setDescricao(dadosNovos.getDescricao());
                    existente.setPrioridade(dadosNovos.getPrioridade());
                    return chamadoRepository.save(existente);
                });
    }

    public boolean excluir(Long id) {
        if (!chamadoRepository.existsById(id)) {
            return false;
        }
        chamadoRepository.deleteById(id);
        return true;
    }
}

