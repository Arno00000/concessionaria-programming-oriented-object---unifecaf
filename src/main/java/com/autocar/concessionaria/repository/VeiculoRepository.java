package com.autocar.concessionaria.repository;

import com.autocar.concessionaria.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByStatusIgnoreCase(String status);

    List<Veiculo> findByPrecoBetween(Double min, Double max);
}
