package com.autocar.concessionaria.controller;

import com.autocar.concessionaria.model.Veiculo;
import com.autocar.concessionaria.service.VeiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin("*")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    // CREATE
    @PostMapping
    public Veiculo criar(
            @RequestParam Long modeloId,
            @RequestParam Integer ano,
            @RequestParam String cor,
            @RequestParam Double preco,
            @RequestParam Integer quilometragem,
            @RequestParam String status
    ) {
        return veiculoService.criar(modeloId, ano, cor, preco, quilometragem, status);
    }

    // READ
    @GetMapping
    public List<Veiculo> listar() {
        return veiculoService.listar();
    }

    @GetMapping("/disponiveis")
    public List<Veiculo> listarDisponiveis() {
        return veiculoService.listarDisponiveis();
    }

    @GetMapping("/{id}")
    public Veiculo buscarPorId(@PathVariable Long id) {
        return veiculoService.buscarPorId(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        veiculoService.deletar(id);
    }
}
