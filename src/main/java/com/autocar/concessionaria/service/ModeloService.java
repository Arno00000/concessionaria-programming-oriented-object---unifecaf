package com.autocar.concessionaria.service;

import com.autocar.concessionaria.model.Marca;
import com.autocar.concessionaria.model.Modelo;
import com.autocar.concessionaria.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository modeloRepository;
    private final MarcaService marcaService;

    public ModeloService(ModeloRepository modeloRepository, MarcaService marcaService) {
        this.modeloRepository = modeloRepository;
        this.marcaService = marcaService;
    }

    public Modelo criar(String nomeModelo, Long marcaId) {
        Marca marca = marcaService.buscarPorId(marcaId);

        Modelo modelo = Modelo.builder()
                .nome(nomeModelo)
                .marca(marca)
                .build();

        return modeloRepository.save(modelo);
    }

    public List<Modelo> listar() {
        return modeloRepository.findAll();
    }

    public Modelo buscarPorId(Long id) {
        return modeloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modelo não encontrado"));
    }
}
