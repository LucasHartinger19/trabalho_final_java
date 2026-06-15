package model;

public class Van extends Veiculo {

    private double volumeM3;
    private boolean refrigerada;

    public Van(String placa, String motorista, double capacidadeKg, double volumeM3, boolean refrigerada) {
        super(placa, motorista, capacidadeKg);
        this.volumeM3 = volumeM3;
        this.refrigerada = refrigerada;
    }

    public double getVolumeM3() {
        return volumeM3;
    }

    public void setVolumeM3(double volumeM3) {
        this.volumeM3 = volumeM3;
    }

    public boolean isRefrigerada() {
        return refrigerada;
    }

    public void setRefrigerada(boolean refrigerada) {
        this.refrigerada = refrigerada;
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
        double freteBase = pesoCarga * taxaPorKg;
        if (refrigerada) {
            freteBase = freteBase * 1.25;
        }
        return freteBase;
    }

    public double calcularFreteBase(double pesoCarga, double distanciaKm) {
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
        System.out.println("=== Van ===");
        super.exibirDados();
        System.out.println("Volume: " + volumeM3 + " m3");
        System.out.println("Refrigerada: " + (refrigerada ? "Sim" : "Nao"));
    }
}
