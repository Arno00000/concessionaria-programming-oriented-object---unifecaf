package com.autocar.concessionaria.repository;

import com.autocar.concessionaria.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}

