package model;

public abstract class Veiculo {

    private String placa;
    private String motorista;
    private double capacidadeKg;

    public Veiculo(String placa, String motorista, double capacidadeKg) {
        this.placa = placa;
        this.motorista = motorista;
        this.capacidadeKg = capacidadeKg;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMotorista() {
        return motorista;
    }

    public void setMotorista(String motorista) {
        this.motorista = motorista;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public void setCapacidadeKg(double capacidadeKg) {
        this.capacidadeKg = capacidadeKg;
    }

    public abstract double calcularFrete(double pesoCarga, double distanciaKm);

    public void exibirDados() {
        System.out.println("Placa: " + placa);
        System.out.println("Motorista: " + motorista);
        System.out.println("Capacidade: " + capacidadeKg + " kg");
    }
}
