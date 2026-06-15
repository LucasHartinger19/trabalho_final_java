package model;

public class Caminhao extends Veiculo {

    private int numEixos;
    private String tipoCarga;

    public Caminhao(String placa, String motorista, double capacidadeKg, int numEixos, String tipoCarga) {
        super(placa, motorista, capacidadeKg);
        this.numEixos = numEixos;
        this.tipoCarga = tipoCarga;
    }

    public int getNumEixos() {
        return numEixos;
    }

    public void setNumEixos(int numEixos) {
        this.numEixos = numEixos;
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(String tipoCarga) {
        this.tipoCarga = tipoCarga;
    }

    @Override
    public double calcularFrete(double pesoCarga, double distanciaKm) {
        double taxaPorKg;
        if (distanciaKm <= 100) {
            taxaPorKg = 2.50;
        } else if (distanciaKm <= 500) {
            taxaPorKg = 3.80;
        } else {
            taxaPorKg = 5.00;
        }
        return pesoCarga * taxaPorKg;
    }

    @Override
    public void exibirDados() {
        System.out.println("=== Caminhao ===");
        super.exibirDados();
        System.out.println("Numero de Eixos: " + numEixos);
        System.out.println("Tipo de Carga: " + tipoCarga);
    }
}
