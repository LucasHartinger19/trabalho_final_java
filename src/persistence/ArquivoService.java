package persistence;

import model.Caminhao;
import model.Van;
import model.Veiculo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArquivoService {

    private static final String ARQUIVO_VEICULOS = "veiculos.txt";
    private static final String ARQUIVO_FRETES = "fretes.txt";

    public void salvarVeiculos(List<Veiculo> veiculos) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_VEICULOS))) {
            for (Veiculo v : veiculos) {
                if (v instanceof Caminhao) {
                    Caminhao c = (Caminhao) v;
                    bw.write("CAMINHAO;" + c.getPlaca() + ";" + c.getMotorista() + ";" + c.getCapacidadeKg() + ";" + c.getNumEixos() + ";" + c.getTipoCarga());
                } else if (v instanceof Van) {
                    Van van = (Van) v;
                    bw.write("VAN;" + van.getPlaca() + ";" + van.getMotorista() + ";" + van.getCapacidadeKg() + ";" + van.getVolumeM3() + ";" + van.isRefrigerada());
                }
                bw.newLine();
            }
        }
    }

    public void salvarFrete(String registro) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_FRETES, true))) {
            bw.write(registro);
            bw.newLine();
        }
    }

    public List<Veiculo> carregarVeiculos() throws IOException {
        List<Veiculo> veiculos = new ArrayList<>();
        File f = new File(ARQUIVO_VEICULOS);
        if (!f.exists()) {
            return veiculos;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_VEICULOS))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes[0].equals("CAMINHAO")) {
                    String placa = partes[1];
                    String motorista = partes[2];
                    double capacidade = Double.parseDouble(partes[3]);
                    int eixos = Integer.parseInt(partes[4]);
                    String tipoCarga = partes[5];
                    veiculos.add(new Caminhao(placa, motorista, capacidade, eixos, tipoCarga));
                } else if (partes[0].equals("VAN")) {
                    String placa = partes[1];
                    String motorista = partes[2];
                    double capacidade = Double.parseDouble(partes[3]);
                    double volume = Double.parseDouble(partes[4]);
                    boolean refrigerada = Boolean.parseBoolean(partes[5]);
                    veiculos.add(new Van(placa, motorista, capacidade, volume, refrigerada));
                }
            }
        }
        return veiculos;
    }

    public List<String> carregarFretes() throws IOException {
        List<String> fretes = new ArrayList<>();
        File f = new File(ARQUIVO_FRETES);
        if (!f.exists()) {
            return fretes;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_FRETES))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                fretes.add(linha);
            }
        }
        return fretes;
    }
}
