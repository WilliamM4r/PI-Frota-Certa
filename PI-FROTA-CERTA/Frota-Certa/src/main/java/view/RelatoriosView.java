package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import controller.MultaController;
import model.Movimentacao;
import model.Veiculo;
import model.Multa;
import util.EstiloUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.stream.Collectors;

public class RelatoriosView extends JFrame {

    private final MovimentacaoController movimentacaoController;
    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MultaController multaController;

    private JTabbedPane tabbedPane;
    private JButton btnVoltar;

    private JTextField placaDetalhadaField, anoMultaField, placaMultaField;
    private JComboBox<String> mesSomatorioCombo, anoSomatorioCombo;
    private JTextArea resultadoSomatorioArea, resultadoVeiculosInativosArea;

    private JLabel descricaoVeiculoLabel, totalGastoLabel;
    private JTable tabelaGastos;
    private DefaultTableModel tableModel;

    public RelatoriosView(VeiculoController veiculoController,
                          TipoDespesaController tipoDespesaController,
                          MovimentacaoController movimentacaoController,
                          MultaController multaController) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;
        this.multaController = multaController;

        configurarJanela();
        montarLayout();
        adicionarListeners();
    }

    private void configurarJanela() {
        setTitle("Painel de Relatórios Analíticos | FrotaCerta");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);
    }

    private void montarLayout() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(EstiloUI.FONTE_TITULO_SECAO.deriveFont(Font.PLAIN, 16f));

        tabbedPane.addTab("1. Gastos Detalhados por Veículo", criarPainelGastosDetalhados());
        tabbedPane.addTab("2/3/4. Relatórios de Somatório da Frota", criarPainelSomatorios());
        tabbedPane.addTab("5. Veículos Inativos", criarPainelVeiculosInativos());
        tabbedPane.addTab("6. Relatório de Multas", criarPainelMultas());

        add(tabbedPane, BorderLayout.CENTER);
        add(criarPainelBotoesFundo(), BorderLayout.SOUTH);
    }

    private JPanel criarPainelBotoesFundo() {
        JPanel painelFundo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        painelFundo.setBackground(EstiloUI.COR_FUNDO_JANELA);

        btnVoltar = criarBotao("Voltar ao Menu Principal", Color.GRAY.darker());
        painelFundo.add(btnVoltar);
        return painelFundo;
    }

    private JPanel criarPainelGastosDetalhados() {
        JPanel painelGeral = new JPanel(new BorderLayout(15, 15));
        painelGeral.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelGeral.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);

        placaDetalhadaField = criarCampoTexto(10);
        JButton btnPesquisar = criarBotao("Gerar Detalhes", EstiloUI.COR_PRINCIPAL);

        painelTopo.add(criarLabel("Placa do Veículo:"));
        painelTopo.add(placaDetalhadaField);
        painelTopo.add(btnPesquisar);

        btnPesquisar.addActionListener(e -> gerarRelatorioDetalhado(placaDetalhadaField.getText().trim().toUpperCase()));

        painelGeral.add(painelTopo, BorderLayout.NORTH);

        JPanel painelCentral = new JPanel(new GridLayout(1, 2, 15, 0));
        painelCentral.setBackground(EstiloUI.COR_FUNDO_JANELA);

        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setLayout(new BoxLayout(painelEsquerdo, BoxLayout.Y_AXIS));
        painelEsquerdo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelEsquerdo.setBorder(criarBordaComTitulo("Descrição do Veículo e Totais"));

        descricaoVeiculoLabel = criarLabelDescricao("Status: Aguardando placa...");
        totalGastoLabel = criarLabelTotal("Total Gasto: R$ 0,00");

        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 20)));
        painelEsquerdo.add(descricaoVeiculoLabel);
        painelEsquerdo.add(Box.createRigidArea(new Dimension(0, 30)));
        painelEsquerdo.add(totalGastoLabel);
        painelEsquerdo.add(Box.createVerticalGlue());

        String[] colunas = {"Data", "Tipo de Gasto", "Descrição", "Valor"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabelaGastos = new JTable(tableModel);
        estilizarTabela(tabelaGastos);

        JScrollPane scrollPane = new JScrollPane(tabelaGastos);
        scrollPane.setBorder(criarBordaComTitulo("Gastos Detalhados"));
        scrollPane.getViewport().setBackground(EstiloUI.COR_FUNDO_JANELA.darker());

        JPanel painelDireito = new JPanel(new BorderLayout());
        painelDireito.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelDireito.add(scrollPane, BorderLayout.CENTER);

        painelCentral.add(painelEsquerdo);
        painelCentral.add(painelDireito);
        painelGeral.add(painelCentral, BorderLayout.CENTER);

        return painelGeral;
    }

    private JPanel criarPainelSomatorios() {
        JPanel painelGeral = new JPanel(new BorderLayout(10, 10));
        painelGeral.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelGeral.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);

        mesSomatorioCombo = new JComboBox<>(new String[]{"Mês", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        anoSomatorioCombo = new JComboBox<>(new String[]{"Ano", "2023", "2024", "2025"}); // Exemplo de anos

        JButton btnGerarTotais = criarBotao("Gerar Somatórios", EstiloUI.COR_PRINCIPAL);

        painelTopo.add(criarLabel("Filtrar Por:"));
        painelTopo.add(mesSomatorioCombo);
        painelTopo.add(anoSomatorioCombo);
        painelTopo.add(btnGerarTotais);

        painelGeral.add(painelTopo, BorderLayout.NORTH);

        resultadoSomatorioArea = new JTextArea("Selecione o mês/ano e clique em 'Gerar Somatórios'.");
        resultadoSomatorioArea.setEditable(false);
        resultadoSomatorioArea.setFont(EstiloUI.FONTE_PADRAO);
        resultadoSomatorioArea.setBackground(EstiloUI.COR_FUNDO_JANELA.darker());
        resultadoSomatorioArea.setForeground(EstiloUI.COR_TEXTO_CLARO);

        JScrollPane scrollPane = new JScrollPane(resultadoSomatorioArea);
        scrollPane.setBorder(criarBordaComTitulo("Resultados Financeiros da Frota (Itens 2, 3 e 4)"));
        painelGeral.add(scrollPane, BorderLayout.CENTER);

        btnGerarTotais.addActionListener(this::gerarRelatorioSomatorio);

        return painelGeral;
    }

    private JPanel criarPainelVeiculosInativos() {
        JPanel painelGeral = new JPanel(new BorderLayout(10, 10));
        painelGeral.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelGeral.setBorder(new EmptyBorder(15, 15, 15, 15));

        JButton btnListarInativos = criarBotao("Listar Veículos Inativos", EstiloUI.COR_PRINCIPAL);

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTopo.add(btnListarInativos);

        painelGeral.add(painelTopo, BorderLayout.NORTH);

        resultadoVeiculosInativosArea = new JTextArea("Clique em 'Listar Veículos Inativos' para exibir a frota inativa.");
        resultadoVeiculosInativosArea.setEditable(false);
        resultadoVeiculosInativosArea.setFont(EstiloUI.FONTE_PADRAO);
        resultadoVeiculosInativosArea.setBackground(EstiloUI.COR_FUNDO_JANELA.darker());
        resultadoVeiculosInativosArea.setForeground(EstiloUI.COR_TEXTO_CLARO);

        JScrollPane scrollPane = new JScrollPane(resultadoVeiculosInativosArea);
        scrollPane.setBorder(criarBordaComTitulo("Veículos com Status INATIVO"));
        painelGeral.add(scrollPane, BorderLayout.CENTER);

        btnListarInativos.addActionListener(e -> listarVeiculosInativos());

        return painelGeral;
    }

    private JPanel criarPainelMultas() {
        JPanel painelGeral = new JPanel(new BorderLayout(10, 10));
        painelGeral.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelGeral.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);

        placaMultaField = criarCampoTexto(10);
        anoMultaField = criarCampoTexto(5);
        JButton btnGerarMultas = criarBotao("Gerar Relatório de Multas", EstiloUI.COR_PRINCIPAL);

        painelTopo.add(criarLabel("Placa:"));
        painelTopo.add(placaMultaField);
        painelTopo.add(criarLabel("Ano:"));
        painelTopo.add(anoMultaField);
        painelTopo.add(btnGerarMultas);

        painelGeral.add(painelTopo, BorderLayout.NORTH);

        String[] colunas = {"ID da Multa", "Placa", "Valor", "Data Infração", "Status"};
        DefaultTableModel multaTableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable tabelaMultas = new JTable(multaTableModel);
        estilizarTabela(tabelaMultas);

        JScrollPane scrollPane = new JScrollPane(tabelaMultas);
        scrollPane.setBorder(criarBordaComTitulo("Multas Pagas e a Pagar"));
        scrollPane.getViewport().setBackground(EstiloUI.COR_FUNDO_JANELA.darker());
        painelGeral.add(scrollPane, BorderLayout.CENTER);

        btnGerarMultas.addActionListener(e -> gerarRelatorioMultas(multaTableModel));

        return painelGeral;
    }

    private void adicionarListeners() {
        btnVoltar.addActionListener(e -> {
            dispose();
            new MenuPrincipalView(veiculoController, tipoDespesaController, movimentacaoController).setVisible(true);
        });
    }

    private void gerarRelatorioDetalhado(String placa) {
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe a placa para gerar o relatório.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Veiculo veiculo = veiculoController.buscarPorPlaca(placa);

        if (veiculo == null) {
            JOptionPane.showMessageDialog(this, "Veículo com placa " + placa + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            atualizarDescricao(null, 0.0);
            return;
        }

        List<Movimentacao> gastos = List.of();

        carregarTabela(gastos);

        double totalGasto = gastos.stream().mapToDouble(Movimentacao::getValor).sum();
        atualizarDescricao(veiculo, totalGasto);
    }

    private void gerarRelatorioSomatorio(ActionEvent e) {
        String mesStr = (String) mesSomatorioCombo.getSelectedItem();
        String anoStr = (String) anoSomatorioCombo.getSelectedItem();

        if (mesStr.equals("Mês") || anoStr.equals("Ano")) {
            resultadoSomatorioArea.setText("Selecione o Mês e o Ano para gerar os somatórios.");
            return;
        }

        int mes = Integer.parseInt(mesStr);
        int ano = Integer.parseInt(anoStr);

        double totalGeral = 15000.50;

        double totalCombustivel = 8000.25;

        double totalIPVA = 5000.00;

        String resultado = String.format(
                "RELATÓRIOS DA FROTA (Mês %d/%d)\n" +
                        "-------------------------------------------\n" +
                        "1. Somatório Geral da Frota: R$ %.2f\n" +
                        "2. Total Gasto com Combustível: R$ %.2f\n" +
                        "3. Somatório IPVA (Ano %d): R$ %.2f\n",
                mes, ano, totalGeral, totalCombustivel, ano, totalIPVA
        );

        resultadoSomatorioArea.setText(resultado);
    }

    private void listarVeiculosInativos() {
        resultadoVeiculosInativosArea.setText("LISTA DE VEÍCULOS INATIVOS NA FROTA:\n" +
                "-------------------------------------\n");

        List<Veiculo> inativos = veiculoController.listarVeiculosPorStatus(false);

        if (inativos.isEmpty()) {
            resultadoVeiculosInativosArea.append("Nenhum veículo inativo encontrado.");
        } else {
            for (Veiculo v : inativos) {
                resultadoVeiculosInativosArea.append(
                        String.format("Placa: %s | Modelo: %s | Ano: %d\n",
                                v.getPlaca(), v.getModelo(), v.getAnoFabricacao())
                );
            }
        }
    }

    private void gerarRelatorioMultas(DefaultTableModel model) {
        model.setRowCount(0);
        String placa = placaMultaField.getText().trim().toUpperCase();
        String anoStr = anoMultaField.getText().trim();

        if (placa.isEmpty() || anoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha a Placa e o Ano.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int ano = Integer.parseInt(anoStr);
            List<Multa> multas = multaController.listarMultasPorVeiculoEAno(placa, ano);

            if (multas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma multa encontrada para o veículo " + placa + " no ano " + ano + ".", "Resultado", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            for (Multa m : multas) {
                String status = m.isPaga() ? "PAGA" : "A PAGAR";
                model.addRow(new Object[]{
                        m.getIdMulta(),
                        m.getPlacaVeiculo(),
                        String.format("R$ %.2f", m.getValor()),
                        m.getDataInfracao(),
                        status
                });
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "O campo Ano deve ser um número válido.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTabela(List<Movimentacao> gastos) {
        tableModel.setRowCount(0);
        if (gastos == null || gastos.isEmpty()) return;

        for (Movimentacao mov : gastos) {
            String tipoGastoNome = tipoDespesaController.buscarNomePorId(mov.getIdTipoDespesa());
            tableModel.addRow(new Object[]{
                    mov.getData(),
                    tipoGastoNome,
                    mov.getDescricao(),
                    String.format("R$ %.2f", mov.getValor())
            });
        }
    }

    private void atualizarDescricao(Veiculo veiculo, double totalGasto) {
        if (veiculo != null) {
            String status = veiculo.isStatus() ? "ATIVO" : "INATIVO";
            descricaoVeiculoLabel.setText(String.format(
                    "<html><b>Placa:</b> %s<br><b>Marca:</b> %s<br><b>Modelo:</b> %s<br><b>Ano:</b> %d<br><b>Status:</b> %s</html>",
                    veiculo.getPlaca(),
                    veiculo.getMarca(),
                    veiculo.getModelo(),
                    veiculo.getAnoFabricacao(),
                    status
            ));
        } else {
            descricaoVeiculoLabel.setText("<html><b>Status:</b> Veículo não encontrado.</html>");
        }
        totalGastoLabel.setText(String.format("Total Gasto: R$ %.2f", totalGasto));
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(EstiloUI.FONTE_PADRAO);
        label.setForeground(EstiloUI.COR_TEXTO_CLARO);
        return label;
    }

    private JLabel criarLabelDescricao(String texto) {
        JLabel label = criarLabel(texto);
        label.setFont(EstiloUI.FONTE_PADRAO.deriveFont(Font.PLAIN, 15f));
        return label;
    }

    private JLabel criarLabelTotal(String texto) {
        JLabel label = criarLabel(texto);
        label.setFont(EstiloUI.FONTE_TITULO_SECAO.deriveFont(Font.BOLD, 22f));
        label.setForeground(EstiloUI.COR_PRINCIPAL.brighter());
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

    private JButton criarBotao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(200, 35));
        return button;
    }

    private TitledBorder criarBordaComTitulo(String titulo) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(EstiloUI.COR_BORDA, 1), titulo);
        border.setTitleFont(EstiloUI.FONTE_TITULO_SECAO.deriveFont(Font.BOLD, 16f));
        border.setTitleColor(EstiloUI.COR_TEXTO_CLARO.darker());
        return border;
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
        tabela.getTableHeader().setPreferredSize(new Dimension(tabela.getTableHeader().getWidth(), 30));

        tabela.setSelectionBackground(EstiloUI.COR_PRINCIPAL.darker().darker());
        tabela.setSelectionForeground(EstiloUI.COR_TEXTO_CLARO);
    }
}