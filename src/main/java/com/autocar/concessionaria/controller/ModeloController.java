package com.autocar.concessionaria.controller;

import com.autocar.concessionaria.model.Modelo;
import com.autocar.concessionaria.service.ModeloService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    private final ModeloService modeloService;

    public ModeloController(ModeloService modeloService) {
        this.modeloService = modeloService;
    }

    @PostMapping
    public Modelo criar(@RequestParam String nomeModelo,
                        @RequestParam Long marcaId) {
        return modeloService.criar(nomeModelo, marcaId);
    }

    @GetMapping
    public List<Modelo> listar() {
        return modeloService.listar();
    }

    @GetMapping("/{id}")
    public Modelo buscarPorId(@PathVariable Long id) {
        return modeloService.buscarPorId(id);
    }
}
