package view;

import model.Veiculo;

import java.util.List;

public class ConsoleView {

    public void exibirTitulo() {
        System.out.println("=== TRANSPORTADORA ===");
        System.out.println();
    }

    public void exibirResultadoFrete(String tipoVeiculo, double pesoCarga, double distanciaKm, double valorFrete) {
        System.out.println(tipoVeiculo + ":");
        System.out.println("Carga: " + (int) pesoCarga + "kg");
        System.out.println("Distancia: " + (int) distanciaKm + "km");
        System.out.printf("Frete: R$ %.2f%n", valorFrete);
        System.out.println();
    }

    public void exibirResultadoFreteRefrigerado(double pesoCarga, double distanciaKm, double freteBase, double freteFinal) {
        System.out.println("Van Refrigerada:");
        System.out.println("Carga: " + (int) pesoCarga + "kg");
        System.out.println("Distancia: " + (int) distanciaKm + "km");
        System.out.printf("Frete Base: R$ %.2f%n", freteBase);
        System.out.println("Adicional Refrigerado: 25%");
        System.out.printf("Frete Final: R$ %.2f%n", freteFinal);
        System.out.println();
    }

    public void exibirErro(String mensagem) {
        System.out.println("ERRO:");
        System.out.println(mensagem);
        System.out.println();
    }

    public void exibirMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void exibirTabelaFretes(double pesoCarga, double freteCurto, double freteMedio, double freteLongo) {
        System.out.println("Tabela de Fretes (Caminhao) para " + (int) pesoCarga + "kg:");
        System.out.println("---------------------------------------");
        System.out.printf("Curta distancia (80km):    R$ %.2f%n", freteCurto);
        System.out.printf("Media distancia (300km):   R$ %.2f%n", freteMedio);
        System.out.printf("Longa distancia (700km):   R$ %.2f%n", freteLongo);
        System.out.println("---------------------------------------");
        System.out.println();
    }

    public void exibirVeiculos(List<Veiculo> veiculos) {
        System.out.println("Veiculos carregados:");
        for (Veiculo v : veiculos) {
            v.exibirDados();
            System.out.println();
        }
    }

    public void exibirFretes(List<String> fretes) {
        System.out.println("Fretes carregados:");
        for (String f : fretes) {
            System.out.println(f);
        }
        System.out.println();
    }
}
