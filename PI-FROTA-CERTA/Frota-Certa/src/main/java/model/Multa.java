package model;

import java.time.LocalDate;

public class Multa {

    private int idMulta;
    private String placaVeiculo;
    private double valor;
    private LocalDate dataInfracao;
    private boolean paga;

    public Multa(int idMulta, String placaVeiculo, double valor, LocalDate dataInfracao, boolean paga) {
        this.idMulta = idMulta;
        this.placaVeiculo = placaVeiculo;
        this.valor = valor;
        this.dataInfracao = dataInfracao;
        this.paga = paga;
    }

    public int getIdMulta() { return idMulta; }
    public String getPlacaVeiculo() { return placaVeiculo; }
    public double getValor() { return valor; }
    public LocalDate getDataInfracao() { return dataInfracao; }
    public boolean isPaga() { return paga; }
}