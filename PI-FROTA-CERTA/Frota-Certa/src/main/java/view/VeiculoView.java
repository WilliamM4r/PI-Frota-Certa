package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import model.Veiculo;
import util.EstiloUI;
import util.TemaManager;

public class VeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MovimentacaoController movimentacaoController;

    private DefaultTableModel tableModel;
    private JTable tabelaVeiculos;
    private JPanel painelSuperior;
    private JPanel painelBotoesAcao;
    private JButton btnVoltar, btnNovo, btnEditar, btnExcluir;

    public VeiculoView(
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController,
            MovimentacaoController movimentacaoController) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;

        setTitle("Gestão de Veículos");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        JLabel tituloLabel = new JLabel("VEÍCULOS CADASTRADOS");
        tituloLabel.setFont(EstiloUI.FONTE_TITULO_SECAO);

        btnVoltar = criarBotaoPequeno("Voltar ao Menu", TemaManager.getPrimaria());
        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(this.veiculoController, this.tipoDespesaController, this.movimentacaoController).setVisible(true);
        });

        painelSuperior.add(tituloLabel, BorderLayout.WEST);
        painelSuperior.add(btnVoltar, BorderLayout.EAST);
        add(painelSuperior, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"Placa", "Marca", "Modelo", "Ano", "Km", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaVeiculos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaVeiculos);
        add(scrollPane, BorderLayout.CENTER);

        painelBotoesAcao = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        btnNovo = criarBotaoPequeno("Novo Veículo", TemaManager.getPrimaria());
        btnEditar = criarBotaoPequeno("Editar Selecionado", TemaManager.getPrimaria());
        btnExcluir = criarBotaoPequeno("Excluir Selecionado", TemaManager.getErro());

        painelBotoesAcao.add(btnNovo);
        painelBotoesAcao.add(btnEditar);
        painelBotoesAcao.add(btnExcluir);

        add(painelBotoesAcao, BorderLayout.SOUTH);

        carregarTabela();

        btnNovo.addActionListener(e -> iniciarCadastro());
        btnEditar.addActionListener(e -> iniciarEdicaoPelaLista());
        btnExcluir.addActionListener(e -> iniciarExclusao());

        atualizarTema();
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<Veiculo> todosVeiculos = veiculoController.listarTodosVeiculos();
        if (todosVeiculos != null) {
            for (Veiculo veiculo : todosVeiculos) {
                String status = veiculo.isStatus() ? "ATIVO" : "INATIVO";
                tableModel.addRow(new Object[]{
                        veiculo.getPlaca(),
                        veiculo.getMarca(),
                        veiculo.getModelo(),
                        veiculo.getAnoFabricacao(),
                        veiculo.getQuilometragem(),
                        status
                });
            }
        }
    }

    private void iniciarCadastro() {
        dispose();
        new NovoVeiculoView(this.veiculoController, this.tipoDespesaController, this.movimentacaoController).setVisible(true);
    }

    private void iniciarEdicaoPelaLista() {
        int linha = tabelaVeiculos.getSelectedRow();
        if (linha >= 0) {
            String placa = (String) tableModel.getValueAt(linha, 0);
            Veiculo veiculoParaEditar = veiculoController.buscarPorPlaca(placa);
            if (veiculoParaEditar != null) {
                dispose();
                new EditarVeiculoView(veiculoController, tipoDespesaController, movimentacaoController, veiculoParaEditar).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Veículo não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um veículo para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void iniciarExclusao() {
        int linha = tabelaVeiculos.getSelectedRow();
        if (linha >= 0) {
            String placa = (String) tableModel.getValueAt(linha, 0);
            int confirmacao = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja excluir o veículo de placa: " + placa + "?",
                    "Confirmação de Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (confirmacao == JOptionPane.YES_OPTION) {
                if (veiculoController.excluirVeiculo(placa)) {
                    JOptionPane.showMessageDialog(this, "Veículo excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Falha ao excluir o veículo.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um veículo para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void atualizarTema() {
        Color fundo = TemaManager.getFundoJanela();
        Color texto = TemaManager.getTexto();
        Color primaria = TemaManager.getPrimaria();
        Color erro = TemaManager.getErro();

        getContentPane().setBackground(fundo);
        painelSuperior.setBackground(fundo);
        painelBotoesAcao.setBackground(fundo);

        btnVoltar.setBackground(primaria);
        btnVoltar.setForeground(texto);

        btnNovo.setBackground(primaria);
        btnNovo.setForeground(texto);

        btnEditar.setBackground(primaria);
        btnEditar.setForeground(texto);

        btnExcluir.setBackground(erro);
        btnExcluir.setForeground(texto);

        tabelaVeiculos.setBackground(fundo.darker());
        tabelaVeiculos.setForeground(texto);
        tabelaVeiculos.getTableHeader().setBackground(primaria);
        tabelaVeiculos.getTableHeader().setForeground(texto);
        tabelaVeiculos.setGridColor(fundo.darker());
        tabelaVeiculos.setSelectionBackground(primaria.darker());
        tabelaVeiculos.setSelectionForeground(texto);

        repaint();
        revalidate();
    }

    private JButton criarBotaoPequeno(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(TemaManager.getTexto());
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(180, 40));
        return button;
    }
}