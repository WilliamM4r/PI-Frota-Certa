package view;

import controller.MovimentacaoController;
import controller.TipoDespesaController;
import controller.VeiculoController;
import model.Movimentacao;
import model.TipoDespesa;
import model.Veiculo;
import util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ListarMovimentacoesView extends JFrame {

    private final MovimentacaoController movimentacaoController;
    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;

    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JButton btnNovo, btnEditar, btnExcluir, btnVoltar;

    public ListarMovimentacoesView(
            MovimentacaoController movController,
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController) {

        this.movimentacaoController = movController;
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;

        setTitle("Gerenciar Movimentações");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);

        montarEstrutura();
        carregarDados();
        adicionarListeners();
    }

    private void montarEstrutura() {

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTopo.setBorder(new EmptyBorder(15, 0, 15, 0));

        JLabel titulo = new JLabel("GESTÃO DE MOVIMENTAÇÕES");
        titulo.setFont(EstiloUI.FONTE_TITULO_SECAO);
        titulo.setForeground(EstiloUI.COR_PRINCIPAL);
        painelTopo.add(titulo);

        String[] colunas = {"ID", "Placa", "Tipo Despesa", "Valor (R$)", "Data", "Descrição"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        tabela.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        tabela.setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.setGridColor(EstiloUI.COR_BORDA);
        tabela.setSelectionBackground(EstiloUI.COR_PRINCIPAL);
        tabela.setSelectionForeground(Color.WHITE);
        tabela.setFont(EstiloUI.FONTE_PADRAO);
        tabela.setRowHeight(30);
        tabela.getTableHeader().setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO.darker());
        tabela.getTableHeader().setForeground(EstiloUI.COR_TEXTO_CLARO);
        tabela.getTableHeader().setFont(EstiloUI.FONTE_PADRAO.deriveFont(Font.BOLD));

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA, 1));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        painelBotoes.setBackground(EstiloUI.COR_FUNDO_JANELA);

        btnNovo = criarBotao("Nova Movimentação", EstiloUI.COR_PRINCIPAL);
        btnEditar = criarBotao("Editar Selecionada", new Color(255, 165, 0)); // Laranja
        btnExcluir = criarBotao("Excluir Selecionada", new Color(220, 53, 69)); // Vermelho
        btnVoltar = criarBotao("Voltar ao Menu", Color.GRAY.darker());

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnVoltar);

        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setFont(EstiloUI.FONTE_BOTAO);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(180, 35));
        return btn;
    }

    private void carregarDados() {
        modeloTabela.setRowCount(0);

        List<Movimentacao> movimentacoes = movimentacaoController.listarTodasMovimentacoes();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Movimentacao mov : movimentacoes) {
            String nomeTipo = tipoDespesaController.buscarNomePorId(mov.getIdTipoDespesa());

            modeloTabela.addRow(new Object[]{
                    mov.getIdMovimentacao(),
                    mov.getPlacaVeiculo(),
                    nomeTipo,
                    String.format("%.2f", mov.getValor()),
                    mov.getData().format(formatter),
                    mov.getDescricaoDetalhada()
            });
        }
    }

    private void adicionarListeners() {

        btnNovo.addActionListener(e -> abrirTelaNovaMovimentacao());

        btnEditar.addActionListener(e -> editarMovimentacao());

        btnExcluir.addActionListener(e -> excluirMovimentacao());

        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(veiculoController, tipoDespesaController, movimentacaoController).setVisible(true);
        });
    }

    private void abrirTelaNovaMovimentacao() {
        dispose();
        new MovimentacaoView(movimentacaoController, veiculoController, tipoDespesaController).setVisible(true);
    }

    private void editarMovimentacao() {
        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecione uma movimentação para editar.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
        Movimentacao mov = movimentacaoController.buscarPorId(id);

        if (mov == null) {
            JOptionPane.showMessageDialog(this,
                    "Movimentação não encontrada.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        abrirDialogoEdicao(mov);
    }

    private void abrirDialogoEdicao(Movimentacao mov) {
        JDialog dialog = new JDialog(this, "Editar Movimentação", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);

        JPanel painelForm = new JPanel(new GridBagLayout());
        painelForm.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelForm.setBorder(new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JComboBox<String> placaCombo = new JComboBox<>();
        List<Veiculo> veiculos = veiculoController.listarTodosVeiculos();
        for (Veiculo v : veiculos) {
            placaCombo.addItem(v.getPlaca());
        }
        placaCombo.setSelectedItem(mov.getPlacaVeiculo());

        JComboBox<String> tipoCombo = new JComboBox<>();
        List<TipoDespesa> tipos = tipoDespesaController.listarTodosTipos();
        for (TipoDespesa t : tipos) {
            tipoCombo.addItem(t.getId() + " - " + t.getDescricao());
        }
        tipoCombo.setSelectedItem(mov.getIdTipoDespesa() + " - " + tipoDespesaController.buscarNomePorId(mov.getIdTipoDespesa()));

        JTextField valorField = new JTextField(String.valueOf(mov.getValor()));
        JTextField dataField = new JTextField(mov.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        JTextArea descricaoArea = new JTextArea(mov.getDescricaoDetalhada(), 4, 20);
        descricaoArea.setLineWrap(true);
        descricaoArea.setWrapStyleWord(true);

        gbc.gridx = 0; gbc.gridy = 0;
        painelForm.add(new JLabel("Placa:"), gbc);
        gbc.gridx = 1;
        painelForm.add(placaCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        painelForm.add(new JLabel("Tipo Despesa:"), gbc);
        gbc.gridx = 1;
        painelForm.add(tipoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        painelForm.add(new JLabel("Valor (R$):"), gbc);
        gbc.gridx = 1;
        painelForm.add(valorField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        painelForm.add(new JLabel("Data (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        painelForm.add(dataField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        painelForm.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1;
        JScrollPane scrollDesc = new JScrollPane(descricaoArea);
        painelForm.add(scrollDesc, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        painelBotoes.setBackground(EstiloUI.COR_FUNDO_JANELA);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(EstiloUI.COR_PRINCIPAL);
        btnSalvar.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(Color.GRAY);
        btnCancelar.setForeground(Color.WHITE);

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnCancelar);

        dialog.add(painelForm, BorderLayout.CENTER);
        dialog.add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> {
            try {
                String placa = (String) placaCombo.getSelectedItem();
                String tipoStr = (String) tipoCombo.getSelectedItem();
                int idTipo = Integer.parseInt(tipoStr.split(" - ")[0]);
                double valor = Double.parseDouble(valorField.getText().replace(",", "."));
                LocalDate data = LocalDate.parse(dataField.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                String descricao = descricaoArea.getText().trim();

                mov.setPlacaVeiculo(placa);
                mov.setIdTipoDespesa(idTipo);
                mov.setValor(valor);
                mov.setData(data);
                mov.setDescricaoDetalhada(descricao);

                if (movimentacaoController.atualizarMovimentacao(mov)) {
                    JOptionPane.showMessageDialog(dialog, "Movimentação atualizada com sucesso!");
                    carregarDados();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Erro ao atualizar.", "Erro", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException | DateTimeParseException ex) {
                JOptionPane.showMessageDialog(dialog, "Verifique os valores digitados.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCancelar.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void excluirMovimentacao() {
        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecione uma movimentação para excluir.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modeloTabela.getValueAt(linhaSelecionada, 0);

        int confirma = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja excluir esta movimentação?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirma == JOptionPane.YES_OPTION) {
            if (movimentacaoController.excluirMovimentacao(id)) {
                JOptionPane.showMessageDialog(this, "Movimentação excluída com sucesso!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir movimentação.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}