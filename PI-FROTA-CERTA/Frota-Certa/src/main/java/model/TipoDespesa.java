package model;

import java.io.Serializable;

public class TipoDespesa implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idTipoDespesa;
    private String descricao;

    public TipoDespesa(int idTipoDespesa, String descricao) {
        this.idTipoDespesa = idTipoDespesa;
        this.descricao = descricao;
    }

    public int getIdTipoDespesa() {
        return idTipoDespesa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getId() {
        return idTipoDespesa;
    }
}
