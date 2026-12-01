package com.example.chamados.domain.cadastrar;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "O nome do solicitante é obrigatório") @Size(max = 120)
    String nomeSolicitante;
    @NotBlank(message = "O título é obrigatório") @Size(max = 80)
    String titulo;
    @Size(max = 200, message = "A descrição deve ter no máximo 200 caracteres")
    String descricao;
    @Enumerated(EnumType.STRING)
    Prioridade prioridade;
    public void setPrioridade(Prioridade prioridade){
        this.prioridade = prioridade == null ? Prioridade.BAIXA : prioridade;
    }
}
