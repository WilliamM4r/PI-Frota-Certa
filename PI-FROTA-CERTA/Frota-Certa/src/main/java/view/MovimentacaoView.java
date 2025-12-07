package view;

import javax.swing.*;
import controller.MovimentacaoController;
import controller.VeiculoController;
import controller.TipoDespesaController;
import model.Movimentacao;
import model.TipoDespesa;
import model.Veiculo;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import util.EstiloUI; // Importe a classe de estilos
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class MovimentacaoView extends JFrame {

    private final MovimentacaoController movimentacaoController;
    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;

    private JComboBox<String> placaComboBox;
    private JComboBox<String> tipoDespesaComboBox;
    private JTextField valorField;
    private JTextField dataField;
    private JTextArea descricaoArea;
    private JButton btnRegistrar;
    private JButton btnVoltar;

    public MovimentacaoView(
            MovimentacaoController movController,
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController) {

        this.movimentacaoController = movController;
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;

        setTitle("Lançamento de Movimentação (Despesa)");
        setSize(550, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);

        montarEstrutura();
        carregarDadosComboBoxes();
        adicionarListeners();
    }

    private void montarEstrutura() {

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTopo.setBorder(new EmptyBorder(10, 0, 10, 0));

        JLabel tituloLabel = new JLabel("REGISTRO DE NOVO CUSTO");
        tituloLabel.setFont(EstiloUI.FONTE_TITULO_SECAO);
        tituloLabel.setForeground(EstiloUI.COR_PRINCIPAL);
        painelTopo.add(tituloLabel);

        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelFormulario.setBorder(new EmptyBorder(10, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        placaComboBox = criarComboBox();
        tipoDespesaComboBox = criarComboBox();
        valorField = criarCampoTexto(15);
        dataField = criarCampoTexto(15);
        descricaoArea = criarAreaTexto(4, 15);

        btnRegistrar = criarBotaoAcao("Registrar Despesa", EstiloUI.COR_PRINCIPAL);
        btnVoltar = criarBotaoAcao("Voltar ao Menu Principal", Color.GRAY.darker());

        gbc.gridx = 0; gbc.gridy = 0;
        painelFormulario.add(criarLabel("Veículo (Placa):"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(placaComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        painelFormulario.add(criarLabel("Tipo de Despesa:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(tipoDespesaComboBox, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        painelFormulario.add(criarLabel("Valor (R$):"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(valorField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        painelFormulario.add(criarLabel("Data (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(dataField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        painelFormulario.add(criarLabel("Descrição Detalhada:"), gbc);

        gbc.gridx = 1;
        gbc.weighty = 0.5;
        JScrollPane scrollDescricao = new JScrollPane(descricaoArea);
        scrollDescricao.setBorder(new LineBorder(EstiloUI.COR_BORDA.darker(), 1));
        painelFormulario.add(scrollDescricao, gbc);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        painelAcoes.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelAcoes.add(btnRegistrar);
        painelAcoes.add(btnVoltar);

        add(painelTopo, BorderLayout.NORTH);
        add(painelFormulario, BorderLayout.CENTER);
        add(painelAcoes, BorderLayout.SOUTH);
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(EstiloUI.FONTE_PADRAO);
        label.setForeground(EstiloUI.COR_TEXTO_CLARO);
        return label;
    }

    private JTextField criarCampoTexto(int colunas) {
        JTextField campo = new JTextField(colunas);
        campo.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        campo.setForeground(EstiloUI.COR_TEXTO_CLARO);
        campo.setCaretColor(EstiloUI.COR_PRINCIPAL);
        campo.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA.darker(), 1));
        return campo;
    }

    private JTextArea criarAreaTexto(int linhas, int colunas) {
        JTextArea area = new JTextArea(linhas, colunas);
        area.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        area.setForeground(EstiloUI.COR_TEXTO_CLARO);
        area.setCaretColor(EstiloUI.COR_PRINCIPAL);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private JComboBox<String> criarComboBox() {
        JComboBox<String> combo = new JComboBox<>();
        combo.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        combo.setForeground(EstiloUI.COR_TEXTO_CLARO);
        combo.setFont(EstiloUI.FONTE_PADRAO);
        ((JLabel)combo.getRenderer()).setOpaque(true);
        ((JLabel)combo.getRenderer()).setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        ((JLabel)combo.getRenderer()).setForeground(EstiloUI.COR_TEXTO_CLARO);
        return combo;
    }

    private JButton criarBotaoAcao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(200, 35));
        return button;
    }

    private void carregarDadosComboBoxes() {

        List<Veiculo> veiculos = veiculoController.listarTodosVeiculos();
        placaComboBox.removeAllItems();

        if (veiculos != null) {
            for (Veiculo v : veiculos) {
                placaComboBox.addItem(v.getPlaca());
            }
        } else {
            placaComboBox.addItem("Nenhum veículo encontrado");
            placaComboBox.setEnabled(false);
        }

        List<TipoDespesa> tipos = tipoDespesaController.listarTodosTipos();
        tipoDespesaComboBox.removeAllItems();

        if (tipos != null) {
            for (TipoDespesa t : tipos) {
                tipoDespesaComboBox.addItem(t.getId() + " - " + t.getDescricao());
            }
        } else {
            tipoDespesaComboBox.addItem("Nenhum tipo de despesa encontrado");
            tipoDespesaComboBox.setEnabled(false);
        }
    }

    private void adicionarListeners() {

        btnRegistrar.addActionListener(e -> registrarMovimentacao());

        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(
                    veiculoController,
                    tipoDespesaController,
                    movimentacaoController
            ).setVisible(true);
        });
    }

    private void registrarMovimentacao() {

        String placaSelecionada = (String) placaComboBox.getSelectedItem();
        String tipoDespesaStr = (String) tipoDespesaComboBox.getSelectedItem();
        String valorStr = valorField.getText();
        String dataStr = dataField.getText();
        String descricao = descricaoArea.getText().trim();

        if (placaSelecionada == null || placaSelecionada.contains("Nenhum") || tipoDespesaStr == null || tipoDespesaStr.contains("Nenhum") ||
                valorStr.isEmpty() || dataStr.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Preencha todos os campos obrigatórios (selecione veículo e tipo de despesa).",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double valor = Double.parseDouble(valorStr.replace(",", "."));

            int idTipoDespesa = Integer.parseInt(tipoDespesaStr.split(" - ")[0]);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate data = LocalDate.parse(dataStr, formatter);

            Movimentacao mov = new Movimentacao(placaSelecionada,idTipoDespesa,valor,data,descricao); // Use o construtor vazio
            mov.setPlacaVeiculo(placaSelecionada);
            mov.setIdTipoDespesa(idTipoDespesa);
            mov.setValor(valor);
            mov.setData(data);
            mov.setDescricaoDetalhada(descricao);


            if (movimentacaoController.registrarMovimentacao(mov)) {
                JOptionPane.showMessageDialog(this,
                        "Despesa registrada com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                valorField.setText("");
                dataField.setText("");
                descricaoArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Erro ao registrar a despesa.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException | DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Verifique o formato do Valor (ex: 120.50) e da Data (dd/MM/yyyy).",
                    "Erro de Formato",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}