package model;

import java.io.Serializable;

public class Veiculo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String placa;
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private boolean status;
    private double quilometragem;

    public Veiculo() {
        this.placa = "";
        this.marca = "";
        this.modelo = "";
        this.anoFabricacao = 0;
        this.status = true;
        this.quilometragem = 0.0;
    }

    public Veiculo(String placa, String marca, String modelo,
                   int anoFabricacao, double quilometragem) {

        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = true;
        this.quilometragem = quilometragem;
    }

    public Veiculo(String placa, String marca, String modelo,
                   int anoFabricacao, boolean status, double quilometragem) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = status;
        this.quilometragem = quilometragem;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public boolean isStatus() {
        return status;
    }

    public double getQuilometragem() {
        return quilometragem;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setQuilometragem(double quilometragem) {
        this.quilometragem = quilometragem;
    }
}
