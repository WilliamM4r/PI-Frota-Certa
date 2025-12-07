package view;

import javax.swing.*;
import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import java.awt.*;
import model.Veiculo;
import javax.swing.border.EmptyBorder;
import util.EstiloUI;

public class EditarVeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MovimentacaoController movimentacaoController;
    private final Veiculo veiculoOriginal;

    private JTextField placaField;
    private JTextField marcaField;
    private JTextField modeloField;
    private JTextField anoField;
    private JTextField quilometragemField;
    private JCheckBox ativoCheckBox;
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnVoltar;

    public EditarVeiculoView(
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController,
            MovimentacaoController movimentacaoController,
            Veiculo veiculoOriginal
    ) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;
        this.veiculoOriginal = veiculoOriginal;

        setTitle("Editar Veículo: " + veiculoOriginal.getPlaca());
        setSize(550, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelTopo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelTopo.setBorder(new EmptyBorder(10, 0, 10, 0));

        JLabel tituloLabel = new JLabel("EDITAR VEÍCULO: " + veiculoOriginal.getPlaca());
        tituloLabel.setFont(EstiloUI.FONTE_TITULO_SECAO);
        tituloLabel.setForeground(EstiloUI.COR_PRINCIPAL);
        painelTopo.add(tituloLabel);
        add(painelTopo, BorderLayout.NORTH);

        JPanel painelCadastro = new JPanel(new GridBagLayout());
        painelCadastro.setBackground(EstiloUI.COR_FUNDO_JANELA);
        painelCadastro.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 8, 10, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        placaField = criarCampoTexto(15);
        marcaField = criarCampoTexto(15);
        modeloField = criarCampoTexto(15);
        anoField = criarCampoTexto(15);
        quilometragemField = criarCampoTexto(15);
        ativoCheckBox = criarCheckBox("Ativo");

        placaField.setText(veiculoOriginal.getPlaca());
        marcaField.setText(veiculoOriginal.getMarca());
        modeloField.setText(veiculoOriginal.getModelo());
        anoField.setText(String.valueOf(veiculoOriginal.getAnoFabricacao()));
        quilometragemField.setText(String.format("%.2f", veiculoOriginal.getQuilometragem()).replace(",", "."));
        ativoCheckBox.setSelected(veiculoOriginal.isStatus());

        placaField.setEditable(false);
        placaField.setBackground(EstiloUI.COR_FUNDO_JANELA.darker());

        gbc.gridx = 0; gbc.gridy = 0;
        painelCadastro.add(criarLabel("Placa:"), gbc);
        gbc.gridx = 1;
        painelCadastro.add(placaField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        painelCadastro.add(criarLabel("Marca:"), gbc);
        gbc.gridx = 1;
        painelCadastro.add(marcaField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        painelCadastro.add(criarLabel("Modelo:"), gbc);
        gbc.gridx = 1;
        painelCadastro.add(modeloField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        painelCadastro.add(criarLabel("Ano de Fabricação:"), gbc);
        gbc.gridx = 1;
        painelCadastro.add(anoField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        painelCadastro.add(criarLabel("Quilometragem:"), gbc);
        gbc.gridx = 1;
        painelCadastro.add(quilometragemField, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        painelCadastro.add(criarLabel("Status:"), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(ativoCheckBox, gbc);

        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        painelAcoes.setBackground(EstiloUI.COR_FUNDO_JANELA);

        btnSalvar = criarBotaoAcao("Salvar Edição", EstiloUI.COR_PRINCIPAL);
        btnExcluir = criarBotaoAcao("Excluir Veículo", EstiloUI.COR_ERRO.darker());
        btnVoltar = criarBotaoAcao("Cancelar", Color.GRAY);

        painelAcoes.add(btnSalvar);
        painelAcoes.add(btnExcluir);
        painelAcoes.add(btnVoltar);

        btnSalvar.addActionListener(e -> salvarEdicao());
        btnExcluir.addActionListener(e -> excluirVeiculo());
        btnVoltar.addActionListener(e -> retornarParaVeiculoView());

        add(painelCadastro, BorderLayout.CENTER);
        add(painelAcoes, BorderLayout.SOUTH);

        pack();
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

    private JCheckBox criarCheckBox(String texto) {
        JCheckBox check = new JCheckBox(texto);
        check.setBackground(EstiloUI.COR_FUNDO_JANELA);
        check.setForeground(EstiloUI.COR_TEXTO_CLARO);
        check.setFont(EstiloUI.FONTE_PADRAO);
        return check;
    }

    private JButton criarBotaoAcao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 35));
        return button;
    }

    private void salvarEdicao() {
        try {
            String novaMarca = marcaField.getText().trim();
            String novoModelo = modeloField.getText().trim();
            boolean novoStatus = ativoCheckBox.isSelected();

            if (novaMarca.isEmpty() || novoModelo.isEmpty() || anoField.getText().trim().isEmpty() || quilometragemField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Preencha todos os campos obrigatórios.",
                        "Erro de Validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int novoAno = Integer.parseInt(anoField.getText().trim());
            double novaKm = Double.parseDouble(quilometragemField.getText().trim().replace(",", "."));

            veiculoOriginal.setMarca(novaMarca);
            veiculoOriginal.setModelo(novoModelo);
            veiculoOriginal.setAnoFabricacao(novoAno);
            veiculoOriginal.setQuilometragem(novaKm);
            veiculoOriginal.setStatus(novoStatus);

            if (veiculoController.atualizarVeiculo(veiculoOriginal)) {
                JOptionPane.showMessageDialog(this,
                        "Veículo atualizado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                retornarParaVeiculoView();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Erro ao atualizar veículo.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Os campos 'Ano de Fabricação' e 'Quilometragem' devem ser numéricos.",
                    "Erro de Dados",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado ao salvar edição: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirVeiculo() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja EXCLUIR o veículo " + veiculoOriginal.getPlaca() + "?\nEsta ação é irreversível!",
                "Confirmação de Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (veiculoController.excluirVeiculo(veiculoOriginal.getPlaca())) {
                JOptionPane.showMessageDialog(this, "Veículo excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                retornarParaVeiculoView();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir veículo.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void retornarParaVeiculoView() {
        dispose();
        new VeiculoView(
                this.veiculoController,
                this.tipoDespesaController,
                this.movimentacaoController
        ).setVisible(true);
    }
}
