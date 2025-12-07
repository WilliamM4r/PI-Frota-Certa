package controller;

import model.TipoDespesa;
import DataAccessObject.ArquivoDAO;
import java.util.ArrayList;
import java.util.List;


public class TipoDespesaController {

    private List<TipoDespesa> tiposDespesa;
    private static final String NOME_ARQUIVO_TIPOS = "tipos_despesa.txt";

    public TipoDespesaController() {

        @SuppressWarnings("unchecked")
        List<TipoDespesa> dadosCarregados =
                (List<TipoDespesa>) ArquivoDAO.lerDados(NOME_ARQUIVO_TIPOS);

        if (dadosCarregados != null) {
            this.tiposDespesa = dadosCarregados;
        } else {
            this.tiposDespesa = new ArrayList<>();

            // Tipos padrão iniciais
            tiposDespesa.add(new TipoDespesa(1, "Combustível"));
            tiposDespesa.add(new TipoDespesa(2, "Manutenção Mecânica"));
            tiposDespesa.add(new TipoDespesa(3, "IPVA / Taxas"));

            salvarDados();
        }
    }

    private void salvarDados() {
        ArquivoDAO.salvarDados(this.tiposDespesa, NOME_ARQUIVO_TIPOS);
    }

    private int gerarProximoId() {
        if (tiposDespesa.isEmpty()) return 1;

        int max = 0;
        for (TipoDespesa t : tiposDespesa) {
            if (t.getId() > max) {
                max = t.getId();
            }
        }
        return max + 1;
    }


    public boolean cadastrarTipoDespesa(String descricao) {

        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }

        for (TipoDespesa t : tiposDespesa) {
            if (t.getDescricao().equalsIgnoreCase(descricao.trim())) {
                return false;
            }
        }

        int id = gerarProximoId();
        TipoDespesa novo = new TipoDespesa(id, descricao.trim());

        tiposDespesa.add(novo);
        salvarDados();

        return true;
    }


    public List<TipoDespesa> listarTodosTipos() {
        return new ArrayList<>(this.tiposDespesa);
    }

    public TipoDespesa buscarPorId(int id) {
        for (TipoDespesa t : tiposDespesa) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public String buscarNomePorId(int id) {
        TipoDespesa encontrado = buscarPorId(id);

        if (encontrado != null) {
            return encontrado.getDescricao();
        } else {
            return "ID " + id + " (Não Encontrado)";
        }
    }

    public boolean atualizarTipoDespesa(TipoDespesa atualizado) {

        if (atualizado == null) return false;

        TipoDespesa antigo = buscarPorId(atualizado.getId());
        if (antigo == null) return false;

        antigo.setDescricao(atualizado.getDescricao());
        salvarDados();

        return true;
    }


    public boolean excluirTipoDespesa(int id) {
        TipoDespesa encontrado = buscarPorId(id);

        if (encontrado != null) {
            tiposDespesa.remove(encontrado);
            salvarDados();
            return true;
        }

        return false;
    }
}
