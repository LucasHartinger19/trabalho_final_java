package main;

import controller.TransportadoraController;
import model.Caminhao;
import model.CargaExcedidaException;
import model.Van;
import view.ConsoleView;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        TransportadoraController controller = new TransportadoraController();
        ConsoleView view = new ConsoleView();

        view.exibirTitulo();

        Caminhao caminhao = new Caminhao("ABC-1234", "Carlos", 5000, 6, "Geral");
        Van van = new Van("XYZ-9999", "Joao", 800, 10.5, true);
        controller.cadastrarVeiculo(caminhao);
        controller.cadastrarVeiculo(van);

        double frete1 = controller.calcularFrete(caminhao, 200, 80);
        view.exibirResultadoFrete("Caminhao", 200, 80, frete1);

        double freteBase = controller.calcularFreteBase(van, 500, 300);
        double freteFinal = controller.calcularFrete(van, 500, 300);
        view.exibirResultadoFreteRefrigerado(500, 300, freteBase, freteFinal);

        try {
            controller.calcularFrete(van, 1000, 100);
        } catch (CargaExcedidaException e) {
            view.exibirErro(e.getMessage());
        }

        double freteCurto = controller.calcularFrete(caminhao, 200, 80);
        double freteMedio = controller.calcularFrete(caminhao, 200, 300);
        double freteLongo = controller.calcularFrete(caminhao, 200, 700);
        view.exibirTabelaFretes(200, freteCurto, freteMedio, freteLongo);

        try {
            String registroFrete1 = "Caminhao;" + caminhao.getPlaca() + ";200kg;80km;R$ " + String.format("%.2f", frete1);
            String registroFrete2 = "Van;" + van.getPlaca() + ";500kg;300km;R$ " + String.format("%.2f", freteFinal);
            controller.registrarFrete(registroFrete1);
            controller.registrarFrete(registroFrete2);
            controller.salvarDados();
            view.exibirMensagem("Dados salvos com sucesso.");
            view.exibirMensagem("");
        } catch (IOException e) {
            view.exibirErro("Erro ao salvar dados: " + e.getMessage());
        }

        try {
            List<model.Veiculo> veiculosCarregados = controller.carregarVeiculos();
            view.exibirVeiculos(veiculosCarregados);

            List<String> fretesCarregados = controller.carregarFretes();
            view.exibirFretes(fretesCarregados);
        } catch (IOException e) {
            view.exibirErro("Erro ao carregar dados: " + e.getMessage());
        }
    }
}
