package view;

import javax.swing.*;
import java.awt.*;
import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import model.Veiculo;
import util.EstiloUI;

public class NovoVeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MovimentacaoController movimentacaoController;

    private JTextField campoPlaca, campoMarca, campoModelo, campoAno, campoQuilometragem;
    private JCheckBox checkStatus;

    public NovoVeiculoView(VeiculoController veiculoController,
                           TipoDespesaController tipoDespesaController,
                           MovimentacaoController movimentacaoController) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;

        configurarJanela();
        montarEstrutura();
    }

    private void configurarJanela() {
        setTitle("Cadastro de Novo Veículo");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(EstiloUI.COR_FUNDO_JANELA);
    }

    private void montarEstrutura() {
        JLabel titulo = new JLabel("NOVO REGISTRO DE VEÍCULO");
        titulo.setFont(EstiloUI.FONTE_TITULO_SECAO);
        titulo.setForeground(EstiloUI.COR_PRINCIPAL);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topo.setBackground(EstiloUI.COR_FUNDO_JANELA);
        topo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        topo.add(titulo);
        add(topo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 2, 15, 15));
        form.setBackground(EstiloUI.COR_FUNDO_JANELA);
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        campoPlaca = criarCampoTexto("Placa:", form);
        campoMarca = criarCampoTexto("Marca:", form);
        campoModelo = criarCampoTexto("Modelo:", form);
        campoAno = criarCampoTexto("Ano Fabricação:", form);
        campoQuilometragem = criarCampoTexto("Quilometragem Atual:", form);

        checkStatus = new JCheckBox("Veículo Ativo?");
        checkStatus.setSelected(true);
        checkStatus.setBackground(EstiloUI.COR_FUNDO_JANELA);
        checkStatus.setForeground(EstiloUI.COR_TEXTO_CLARO);
        checkStatus.setFont(EstiloUI.FONTE_PADRAO);
        form.add(new JLabel(""));
        form.add(checkStatus);

        add(form, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        acoes.setBackground(EstiloUI.COR_FUNDO_JANELA);

        JButton btnSalvar = criarBotao("Salvar Cadastro", EstiloUI.COR_PRINCIPAL);
        JButton btnCancelar = criarBotao("Cancelar", EstiloUI.COR_ERRO);

        btnSalvar.addActionListener(e -> salvarVeiculo());
        btnCancelar.addActionListener(e -> voltarParaVeiculoView());

        acoes.add(btnSalvar);
        acoes.add(btnCancelar);

        add(acoes, BorderLayout.SOUTH);
    }

    private JTextField criarCampoTexto(String labelTexto, JPanel painel) {
        JLabel label = new JLabel(labelTexto);
        label.setFont(EstiloUI.FONTE_PADRAO);
        label.setForeground(EstiloUI.COR_TEXTO_CLARO);

        JTextField campo = new JTextField(10);
        campo.setBackground(EstiloUI.COR_FUNDO_BOTAO_PADRAO);
        campo.setForeground(EstiloUI.COR_TEXTO_CLARO);
        campo.setCaretColor(EstiloUI.COR_PRINCIPAL);
        campo.setBorder(BorderFactory.createLineBorder(EstiloUI.COR_BORDA.darker(), 1));

        painel.add(label);
        painel.add(campo);
        return campo;
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton button = new JButton(texto);
        button.setFont(EstiloUI.FONTE_BOTAO);
        button.setBackground(corFundo);
        button.setForeground(EstiloUI.COR_TEXTO_CLARO);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 35));
        return button;
    }

    private void salvarVeiculo() {
        try {
            Veiculo novo = new Veiculo("", "", "", 0, 0.0);
            novo.setPlaca(campoPlaca.getText().toUpperCase());
            novo.setMarca(campoMarca.getText());
            novo.setModelo(campoModelo.getText());
            novo.setAnoFabricacao(Integer.parseInt(campoAno.getText()));
            novo.setQuilometragem(Double.parseDouble(campoQuilometragem.getText().replace(",", ".")));
            novo.setStatus(checkStatus.isSelected());

            if (veiculoController.cadastrarVeiculo(novo)) {
                JOptionPane.showMessageDialog(this, "Veículo cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                voltarParaVeiculoView();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar veículo. Verifique a placa.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ano e Quilometragem devem ser números válidos.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void voltarParaVeiculoView() {
        dispose();
        new VeiculoView(veiculoController, tipoDespesaController, movimentacaoController).setVisible(true);
    }
}
