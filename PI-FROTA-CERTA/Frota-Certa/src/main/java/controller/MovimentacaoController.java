package controller;

import DataAccessObject.ArquivoDAO;
import model.Movimentacao;
import model.TipoDespesa;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MovimentacaoController {

    private List<Movimentacao> movimentacoes;
    private static final String NOME_ARQUIVO_MOV = "movimentacoes.dat";

    private List<TipoDespesa> mockTiposDespesa;

    public MovimentacaoController() {
        @SuppressWarnings("unchecked")
        List<Movimentacao> dadosCarregados =
                (List<Movimentacao>) ArquivoDAO.lerDados(NOME_ARQUIVO_MOV);

        if (dadosCarregados != null) {
            this.movimentacoes = dadosCarregados;
        } else {
            this.movimentacoes = new ArrayList<>();
        }

        inicializarMockTiposDespesa();
    }

    private void inicializarMockTiposDespesa() {
        mockTiposDespesa = new ArrayList<>();
        mockTiposDespesa.add(new TipoDespesa(1, "Combustível"));
        mockTiposDespesa.add(new TipoDespesa(2, "IPVA"));
        mockTiposDespesa.add(new TipoDespesa(3, "Manutenção"));
        mockTiposDespesa.add(new TipoDespesa(4, "Seguro"));
    }

    private void salvarDados() {
        ArquivoDAO.salvarDados(this.movimentacoes, NOME_ARQUIVO_MOV);
    }

    public boolean registrarMovimentacao(Movimentacao movimentacao) {
        if (movimentacao == null) {
            return false;
        }

        int nextId = this.movimentacoes.stream()
                .mapToInt(Movimentacao::getIdMovimentacao)
                .max()
                .orElse(0) + 1;

        movimentacao.setIdTipoDespesa(nextId);

        this.movimentacoes.add(movimentacao);
        salvarDados();
        return true;
    }

    public Movimentacao buscarPorId(int id) {
        return this.movimentacoes.stream()
                .filter(mov -> mov.getIdMovimentacao() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean atualizarMovimentacao(Movimentacao atualizada) {
        if (atualizada == null) {
            return false;
        }

        Movimentacao existente = buscarPorId(atualizada.getIdMovimentacao());

        if (existente == null) {
            System.out.println("ERRO: Movimentação não encontrada para atualizar.");
            return false;
        }

        existente.setPlacaVeiculo(atualizada.getPlacaVeiculo());
        existente.setIdTipoDespesa(atualizada.getIdTipoDespesa());
        existente.setValor(atualizada.getValor());
        existente.setData(atualizada.getData());
        existente.setDescricaoDetalhada(atualizada.getDescricaoDetalhada());

        salvarDados();
        return true;
    }

    public boolean excluirMovimentacao(int id) {
        Movimentacao mov = buscarPorId(id);

        if (mov != null) {
            this.movimentacoes.remove(mov);
            salvarDados();
            return true;
        }

        System.out.println("ERRO: Movimentação não encontrada para exclusão.");
        return false;
    }

    public List<Movimentacao> listarTodasMovimentacoes() {
        return this.movimentacoes;
    }

    public List<Movimentacao> buscarGastosPorPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return this.movimentacoes.stream()
                .filter(mov -> placa.equalsIgnoreCase(mov.getPlacaVeiculo()))
                .collect(Collectors.toList());
    }

    public double somarTodasDespesas(int mes, int ano) {
        return this.movimentacoes.stream()
                .filter(mov -> mov.getData().getYear() == ano && mov.getData().getMonthValue() == mes)
                .mapToDouble(Movimentacao::getValor)
                .sum();
    }

    public double somarDespesasPorTipo(int mes, int ano, int idTipoDespesa) {
        return this.movimentacoes.stream()
                .filter(mov -> mov.getData().getYear() == ano &&
                        mov.getData().getMonthValue() == mes &&
                        mov.getIdTipoDespesa() == idTipoDespesa)
                .mapToDouble(Movimentacao::getValor)
                .sum();
    }

    public double somarDespesasPorTipo(int ano, int idTipoDespesa) {
        return this.movimentacoes.stream()
                .filter(mov -> mov.getData().getYear() == ano &&
                        mov.getIdTipoDespesa() == idTipoDespesa)
                .mapToDouble(Movimentacao::getValor)
                .sum();
    }

    public String buscarNomePorId(int id) {
        return this.mockTiposDespesa.stream()
                .filter(td -> td.getId() == id)
                .map(TipoDespesa::getDescricao)
                .findFirst()
                .orElse("Desconhecido");
    }
}