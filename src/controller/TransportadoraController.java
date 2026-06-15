package controller;

import model.CargaExcedidaException;
import model.Van;
import model.Veiculo;
import persistence.ArquivoService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TransportadoraController {

    private List<Veiculo> veiculos;
    private ArquivoService arquivoService;

    public TransportadoraController() {
        this.veiculos = new ArrayList<>();
        this.arquivoService = new ArquivoService();
    }

    public void cadastrarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }

    public double calcularFrete(Veiculo veiculo, double pesoCarga, double distanciaKm) {
        if (pesoCarga > veiculo.getCapacidadeKg()) {
            throw new CargaExcedidaException("Carga excede a capacidade do veiculo.");
        }
        return veiculo.calcularFrete(pesoCarga, distanciaKm);
    }

    public double calcularFreteBase(Van van, double pesoCarga, double distanciaKm) {
        if (pesoCarga > van.getCapacidadeKg()) {
            throw new CargaExcedidaException("Carga excede a capacidade do veiculo.");
        }
        return van.calcularFreteBase(pesoCarga, distanciaKm);
    }

    public void salvarDados() throws IOException {
        arquivoService.salvarVeiculos(veiculos);
    }

    public void registrarFrete(String registro) throws IOException {
        arquivoService.salvarFrete(registro);
    }

    public List<Veiculo> carregarVeiculos() throws IOException {
        return arquivoService.carregarVeiculos();
    }

    public List<String> carregarFretes() throws IOException {
        return arquivoService.carregarFretes();
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }
}
