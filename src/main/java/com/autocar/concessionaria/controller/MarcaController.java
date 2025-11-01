package com.autocar.concessionaria.controller;

import com.autocar.concessionaria.model.Marca;
import com.autocar.concessionaria.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @PostMapping
    public Marca criar(@RequestBody Marca marca) {
        return marcaService.criar(marca);
    }

    @GetMapping
    public List<Marca> listar() {
        return marcaService.listar();
    }

    @GetMapping("/{id}")
    public Marca buscarPorId(@PathVariable Long id) {
        return marcaService.buscarPorId(id);
    }
}
