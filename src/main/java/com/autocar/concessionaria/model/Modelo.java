package com.autocar.concessionaria.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "modelos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nome;

    @ManyToOne(optional = false)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;
}
