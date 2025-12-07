package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Movimentacao implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idMovimentacao;

    private String placaVeiculo;

    private int idTipoDespesa;

    private double valor;

    private LocalDate data;

    private String descricaoDetalhada;

    private static int proximoId = 1;

    public Movimentacao(String placaVeiculo, int idTipoDespesa, double valor,
                        LocalDate data, String descricaoDetalhada) {

        this.idMovimentacao = proximoId++;
        this.placaVeiculo = placaVeiculo;
        this.idTipoDespesa = idTipoDespesa;
        this.valor = valor;
        this.data = data;
        this.descricaoDetalhada = descricaoDetalhada;
    }

    public Movimentacao(int id, String placaVeiculo, int idTipoDespesa, String descricaoDetalhada, LocalDate data, double valor) {
        this.idMovimentacao = id;
        this.placaVeiculo = placaVeiculo;
        this.idTipoDespesa = idTipoDespesa;
        this.descricaoDetalhada = descricaoDetalhada;
        this.data = data;
        this.valor = valor;
        if (id >= proximoId) proximoId = id + 1;
    }


    public int getIdMovimentacao() {
        return idMovimentacao;
    }

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public int getIdTipoDespesa() {
        return idTipoDespesa;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDescricao() {
        return descricaoDetalhada;
    }

    public String getDescricaoDetalhada() {
        return descricaoDetalhada;
    }

    public void setPlacaVeiculo(String placaVeiculo) {
        this.placaVeiculo = placaVeiculo;
    }

    public void setIdTipoDespesa(int idTipoDespesa) {
        this.idTipoDespesa = idTipoDespesa;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setDescricaoDetalhada(String descricaoDetalhada) {
        this.descricaoDetalhada = descricaoDetalhada;
    }
}
