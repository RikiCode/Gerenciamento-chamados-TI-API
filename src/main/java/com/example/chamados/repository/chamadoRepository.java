package com.example.chamados.repository;

import com.example.chamados.domain.cadastrar.cadastrarChamado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface chamadoRepository extends JpaRepository<cadastrarChamado, Long> {

}
