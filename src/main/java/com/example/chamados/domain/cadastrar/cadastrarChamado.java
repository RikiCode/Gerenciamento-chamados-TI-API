package com.example.chamados.domain.cadastrar;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.example.chamados.domain.Prioridade;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chamados")
@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({
        "id",
        "prioridade",
        "titulo",
        "nomeSolicitante",
        "descricao",
})

public class cadastrarChamado {
    @Id @GeneratedValue( strategy = GenerationType.IDENTITY)
    Long id;
    @NotBlank @Size(max = 120)
    String nomeSolicitante;
    @NotBlank @Size(max = 80)
    String titulo;
    @NotBlank @Size(max = 200)
    String descricao;
    @NotNull @Enumerated(EnumType.STRING)
    Prioridade prioridade;


}
