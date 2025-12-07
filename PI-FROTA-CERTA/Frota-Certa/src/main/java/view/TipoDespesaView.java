package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import model.TipoDespesa;
import java.awt.*;
import java.util.List;
import util.EstiloUI; // Importe a classe de estilos
import javax.swing.border.EmptyBorder; // Importação para espaçamento

public class TipoDespesaView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MovimentacaoController movimentacaoController;

    private JTable tabelaTipos;
    private DefaultTableModel tableModel;
    private JTextField descricaoField;

    private JButton btnCadastrar;
    private JButton btnEditar;
    private JButton btnExcluir;
    private JButton btnVoltar;

    public TipoDespesaView(
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController,
            MovimentacaoController movimentacaoController) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;

        setTitle("Gestão de Tipos de Despesa");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);

        JPanel painelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelTitulo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTitulo.setBorder(new EmptyBorder(10, 0, 10, 0));

        JLabel tituloLabel = new JLabel("GESTÃO DE CATEGORIAS DE CUSTOS");
        tituloLabel.setFont(EstiloUI.FONTE_TITULO_SECAO);
        tituloLabel.setForeground(EstiloUI.COR_PRINCIPAL);
        painelTitulo.add(tituloLabel);
        add(painelTitulo, BorderLayout.NORTH);

        JPanel painelControles = new JPanel(new BorderLayout(10, 0));
        painelControles.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelControles.setBorder(new EmptyBorder(0, 15, 15, 15));

        JPanel painelCampos = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        painelCampos.setBackground(EstiloUI.COR_FUNDO_JANELA);

        JLabel descLabel = new JLabel("Descrição do Tipo:");
        descLabel.setForeground(EstiloUI.COR_TEXTO_CLARO);
        descLabel.setFont(EstiloUI.FONTE_PADRAO);

        descricaoField = criarCampoTexto(20);

        painelCampos.add(descLabel);
        painelCampos.add(descricaoField);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        painelBotoes.setBackground(EstiloUI.COR_FUNDO_JANELA);

        btnCadastrar = criarBotaoAcao("Cadastrar Novo Tipo", EstiloUI.COR_PRINCIPAL);
        btnEditar = criarBotaoAcao("Editar Selecionado", EstiloUI.COR_BORDA.darker());
        btnExcluir = criarBotaoAcao("Excluir Selecionado", EstiloUI.COR_ERRO);

        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        painelControles.add(painelCampos, BorderLayout.WEST);
        painelControles.add(painelBotoes, BorderLayout.CENTER);

        String[] colunas = {"ID", "Descrição"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaTipos = new JTable(tableModel);
        estilizarTabela(tabelaTipos);

        JScrollPane scrollPane = new JScrollPane(tabelaTipos);
        scrollPane.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA, 1)); // Borda sutil no scroll

        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        painelRodape.setBackground(EstiloUI.COR_FUNDO_JANELA);

        btnVoltar = criarBotaoAcao("Voltar ao Menu Principal", Color.GRAY); // Estiliza o botão Voltar
        painelRodape.add(btnVoltar);

        carregarTabela();

        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(
                    this.veiculoController,
                    this.tipoDespesaController,
                    this.movimentacaoController
            ).setVisible(true);
        });

        btnCadastrar.addActionListener(e -> cadastrarTipo());
        btnEditar.addActionListener(e -> editarTipo());
        btnExcluir.addActionListener(e -> excluirTipo());

        tabelaTipos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelaTipos.getSelectedRow() != -1) {
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
                btnEditar.setBackground(EstiloUI.COR_PRINCIPAL.darker());
            } else {
                btnEditar.setEnabled(false);
                btnExcluir.setEnabled(false);
                btnEditar.setBackground(EstiloUI.COR_BORDA.darker());
            }
        });


        add(painelControles, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);
    }

    private JTextField criarCampoTexto(int colunas) {
        JTextField campo = new JTextField(colunas);
        campo.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        campo.setForeground(EstiloUI.COR_TEXTO_CLARO);
        campo.setCaretColor(EstiloUI.COR_PRINCIPAL);
        campo.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA.darker(), 1));
        return campo;
    }

    private JButton criarBotaoAcao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(170, 30));
        return button;
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setBackground(EstiloUI.COR_FUNDO_JANELA.darker());
        tabela.setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.setFont(EstiloUI.FONTE_PADRAO);
        tabela.setGridColor(EstiloUI.COR_BORDA.darker());
        tabela.setRowHeight(25);

        tabela.getTableHeader().setBackground(EstiloUI.COR_PRINCIPAL);
        tabela.getTableHeader().setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.getTableHeader().setFont(EstiloUI.FONTE_BOTAO);

        tabela.setSelectionBackground(EstiloUI.COR_PRINCIPAL.darker().darker());
        tabela.setSelectionForeground(EstiloUI.COR_TEXTO_CLARO);
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<TipoDespesa> todosTipos = tipoDespesaController.listarTodosTipos();
        if (todosTipos != null) {
            for (TipoDespesa tipo : todosTipos) {
                tableModel.addRow(new Object[]{
                        tipo.getIdTipoDespesa(),
                        tipo.getDescricao()
                });
            }
        }
    }

    private void cadastrarTipo() {
        String descricao = descricaoField.getText();
        if (descricao.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "A descrição não pode ser vazia.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        tipoDespesaController.cadastrarTipoDespesa(descricao.trim());
        JOptionPane.showMessageDialog(this, "Tipo de Despesa cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        descricaoField.setText("");
        carregarTabela();
    }

    private void editarTipo() {
        int linhaSelecionada = tabelaTipos.getSelectedRow();
        if (linhaSelecionada != -1) {
            int id = (int) tableModel.getValueAt(linhaSelecionada, 0);
            TipoDespesa tipo = tipoDespesaController.buscarPorId(id);
            if (tipo != null) {
                String novaDescricao = JOptionPane.showInputDialog(this, "Editar descrição:", tipo.getDescricao());
                if (novaDescricao != null && !novaDescricao.trim().isEmpty()) {
                    tipo.setDescricao(novaDescricao.trim());
                    tipoDespesaController.atualizarTipoDespesa(tipo);
                    JOptionPane.showMessageDialog(this, "Tipo de Despesa atualizado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                }
            }
        }
    }

    private void excluirTipo() {
        int linhaSelecionada = tabelaTipos.getSelectedRow();
        if (linhaSelecionada != -1) {
            int id = (int) tableModel.getValueAt(linhaSelecionada, 0);
            String descricao = (String) tableModel.getValueAt(linhaSelecionada, 1);
            int confirmacao = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente excluir o tipo: " + descricao + "?",
                    "Confirmar Exclusão",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirmacao == JOptionPane.YES_OPTION) {
                if (tipoDespesaController.excluirTipoDespesa(id)) {
                    JOptionPane.showMessageDialog(this, "Tipo de despesa excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao excluir o tipo de despesa.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}