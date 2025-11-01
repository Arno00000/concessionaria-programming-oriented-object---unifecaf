package com.autocar.concessionaria.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "veiculos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento com Modelo
    @ManyToOne(optional = false)
    @JoinColumn(name = "modelo_id", nullable = false)
    private Modelo modelo;

    // Atributos simples
    @Column(nullable = false)
    private Integer ano;

    @Column(nullable = false, length = 40)
    private String cor;

    @Column(nullable = false)
    private Double preco;

    @Column(nullable = false)
    private Integer quilometragem;

    @Column(nullable = false, length = 20)
    private String status;
}
