package controller;

import model.Veiculo;
import DataAccessObject.ArquivoDAO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class VeiculoController {

    private List<Veiculo> veiculos;
    private static final String NOME_ARQUIVO_VEICULOS = "veiculos.txt";

    public VeiculoController() {

        @SuppressWarnings("unchecked")
        List<Veiculo> dadosCarregados = (List<Veiculo>) ArquivoDAO.lerDados(NOME_ARQUIVO_VEICULOS);

        if (dadosCarregados != null) {
            this.veiculos = dadosCarregados;
        } else {
            this.veiculos = new ArrayList<>();
        }
    }

    private void salvarDados() {
        ArquivoDAO.salvarDados(this.veiculos, NOME_ARQUIVO_VEICULOS);
    }

    private String normalizarPlaca(String placa) {
        if (placa == null) return null;
        return placa.trim().toUpperCase();
    }

    private boolean placaValida(String placa) {
        if (placa == null) return false;

        String p = placa.trim().toUpperCase();
        return p.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");
    }

    public boolean cadastrarVeiculo(Veiculo novoVeiculo) {

        if (novoVeiculo == null) return false;

        String placa = normalizarPlaca(novoVeiculo.getPlaca());
        novoVeiculo.setPlaca(placa);

        if (!placaValida(placa)) {
            System.out.println("ERRO: Placa inválida → " + placa);
            return false;
        }

        if (buscarPorPlaca(placa) != null) {
            System.out.println("ERRO: Placa já cadastrada → " + placa);
            return false;
        }

        this.veiculos.add(novoVeiculo);
        salvarDados();
        return true;
    }

    public Veiculo buscarPorPlaca(String placa) {

        if (placa == null) return null;

        String placaNormalizada = normalizarPlaca(placa);

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placaNormalizada)) {
                return v;
            }
        }
        return null;
    }

    public List<Veiculo> listarTodosVeiculos() {
        return new ArrayList<>(this.veiculos);
    }

    public boolean atualizarVeiculo(Veiculo atualizado) {

        if (atualizado == null) return false;

        Veiculo existente = buscarPorPlaca(atualizado.getPlaca());

        if (existente == null) {
            System.out.println("ERRO: Veículo não encontrado para atualizar.");
            return false;
        }

        existente.setMarca(atualizado.getMarca());
        existente.setModelo(atualizado.getModelo());
        existente.setAnoFabricacao(atualizado.getAnoFabricacao());
        existente.setQuilometragem(atualizado.getQuilometragem());

        salvarDados();
        return true;
    }

    public boolean excluirVeiculo(String placa) {

        Veiculo v = buscarPorPlaca(placa);

        if (v != null) {
            this.veiculos.remove(v);
            salvarDados();
            return true;
        }
        return false;
    }

    public List<Veiculo> listarOrdenadoPorPlaca() {
        List<Veiculo> lista = new ArrayList<>(this.veiculos);
        Collections.sort(lista, Comparator.comparing(Veiculo::getPlaca));
        return lista;
    }

    public List<Veiculo> listarVeiculosPorStatus(boolean ativo) {
        if (ativo) {
            return listarTodosVeiculos();
        } else {
            return new ArrayList<>();
        }
    }
}
