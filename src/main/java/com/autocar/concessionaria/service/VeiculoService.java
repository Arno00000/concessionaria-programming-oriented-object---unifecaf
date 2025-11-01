package com.autocar.concessionaria.service;

import com.autocar.concessionaria.model.Modelo;
import com.autocar.concessionaria.model.Veiculo;
import com.autocar.concessionaria.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final ModeloService modeloService;

    public VeiculoService(VeiculoRepository veiculoRepository, ModeloService modeloService) {
        this.veiculoRepository = veiculoRepository;
        this.modeloService = modeloService;
    }

    // CREATE
    public Veiculo criar(Long modeloId, Integer ano, String cor,
                         Double preco, Integer quilometragem, String status) {

        // Verifica se o modelo existe no banco
        Modelo modelo = modeloService.buscarPorId(modeloId);
        if (modelo == null) {
            throw new RuntimeException("Erro: modelo com ID " + modeloId + " não encontrado.");
        }

        try {
            Veiculo novo = Veiculo.builder()
                    .modelo(modelo)
                    .ano(ano)
                    .cor(cor)
                    .preco(preco)
                    .quilometragem(quilometragem)
                    .status(status)
                    .build();

            return veiculoRepository.save(novo);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar veículo: " + e.getMessage(), e);
        }
    }

    // READ
    public List<Veiculo> listar() {
        return veiculoRepository.findAll();
    }

    public Veiculo buscarPorId(Long id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo com ID " + id + " não encontrado."));
    }

    // UPDATE
    public Veiculo atualizar(Long id, Long modeloId, Integer ano, String cor,
                             Double preco, Integer quilometragem, String status) {

        Veiculo existente = buscarPorId(id);
        Modelo modelo = modeloService.buscarPorId(modeloId);
        if (modelo == null) {
            throw new RuntimeException("Modelo com ID " + modeloId + " não encontrado.");
        }

        existente.setModelo(modelo);
        existente.setAno(ano);
        existente.setCor(cor);
        existente.setPreco(preco);
        existente.setQuilometragem(quilometragem);
        existente.setStatus(status);

        return veiculoRepository.save(existente);
    }

    // DELETE
    public void deletar(Long id) {
        Veiculo existente = buscarPorId(id);
        veiculoRepository.delete(existente);
    }

    // FILTROS
    public List<Veiculo> listarDisponiveis() {
        return veiculoRepository.findByStatusIgnoreCase("disponivel");
    }

    public List<Veiculo> filtrarPorPreco(Double min, Double max) {
        return veiculoRepository.findByPrecoBetween(min, max);
    }
}
