package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import controller.MultaController;
import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import util.EstiloUI;
import util.TemaManager;
import util.ComponentFactory;

import java.awt.*;

public class MenuPrincipalView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    private final MovimentacaoController movimentacaoController;

    private JToggleButton btnToggleTheme;
    private JPanel painelCardsContainer;
    private JPanel mainPanel;
    private JLabel tituloLabel;

    private JButton btnVeiculos, btnTipos, btnMov, btnRelatorios, btnSair;

    public MenuPrincipalView(
            VeiculoController veiculoController,
            TipoDespesaController tipoDespesaController,
            MovimentacaoController movimentacaoController
    ) {

        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;
        this.movimentacaoController = movimentacaoController;

        setTitle("Menu Principal | FrotaCerta");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(mainPanel);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.setOpaque(false);

        tituloLabel = new JLabel("PAINEL DE GESTÃO DA FROTA", SwingConstants.CENTER);
        tituloLabel.setFont(EstiloUI.FONTE_TITULO_PRINCIPAL.deriveFont(24f));
        painelTopo.add(tituloLabel, BorderLayout.CENTER);

        btnToggleTheme = new JToggleButton();
        btnToggleTheme.setPreferredSize(new Dimension(150, 30));
        btnToggleTheme.setFocusPainted(false);

        JPanel painelTheme = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelTheme.setOpaque(false);
        painelTheme.add(btnToggleTheme);

        painelTopo.add(painelTheme, BorderLayout.EAST);
        mainPanel.add(painelTopo, BorderLayout.NORTH);

        painelCardsContainer = new JPanel(new GridLayout(3, 2, 25, 25));
        painelCardsContainer.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));

        btnVeiculos = criarCard("Gestão de Veículos", "Cadastrar e editar veículos", "Veiculos");
        btnTipos = criarCard("Tipos de Despesa", "Categorias de gasto", "TiposDespesa");
        btnMov = criarCard("Movimentações", "Gerenciar despesas", "Movimentacoes");
        btnRelatorios = criarCard("Relatórios", "Desempenho e custos", "Relatorios");
        btnSair = criarCard("Sair do Sistema", "Encerrar aplicativo", "Sair");

        painelCardsContainer.add(btnVeiculos);
        painelCardsContainer.add(btnTipos);
        painelCardsContainer.add(btnMov);
        painelCardsContainer.add(btnRelatorios);
        painelCardsContainer.add(btnSair);

        mainPanel.add(painelCardsContainer, BorderLayout.CENTER);

        configurarListeners();
        aplicarTema();
    }

    private JButton criarCard(String titulo, String subtitulo, String actionCommand) {

        Color cor = actionCommand.equals("Sair") ? TemaManager.getErro() : TemaManager.getPrimaria();

        JButton button = ComponentFactory.criarCardBotao(
                titulo,
                subtitulo,
                cor,
                TemaManager.getFundoBotao(),
                cor,
                actionCommand
        );

        button.putClientProperty("cleanTitle", titulo);
        button.putClientProperty("cleanSubtitle", subtitulo);

        return button;
    }

    private void configurarListeners() {

        btnToggleTheme.addActionListener(e -> {
            TemaManager.alternarTema();
            aplicarTema();
        });

        btnVeiculos.addActionListener(e -> navegarParaView("Veiculos"));
        btnTipos.addActionListener(e -> navegarParaView("TiposDespesa"));
        btnMov.addActionListener(e -> navegarParaView("Movimentacoes"));
        btnRelatorios.addActionListener(e -> navegarParaView("Relatorios"));
        btnSair.addActionListener(e -> navegarParaView("Sair"));
    }

    private void navegarParaView(String comando) {

        dispose();

        switch (comando) {

            case "Veiculos":
                new VeiculoView(
                        veiculoController,
                        tipoDespesaController,
                        movimentacaoController
                ).setVisible(true);
                break;

            case "TiposDespesa":
                new TipoDespesaView(
                        veiculoController,
                        tipoDespesaController,
                        movimentacaoController
                ).setVisible(true);
                break;

            case "Movimentacoes":
                new ListarMovimentacoesView(
                        movimentacaoController,
                        veiculoController,
                        tipoDespesaController
                ).setVisible(true);
                break;

            case "Relatorios":
                new RelatoriosView(
                        veiculoController,
                        tipoDespesaController,
                        movimentacaoController,
                        new MultaController()
                ).setVisible(true);
                break;

            case "Sair":
                System.exit(0);
                break;
        }
    }

    private void aplicarTema() {

        Color fundoJanela = TemaManager.getFundoJanela();
        Color fundoBotao = TemaManager.getFundoBotao();
        Color corTexto = TemaManager.getTexto();
        Color corPrimaria = TemaManager.getPrimaria();
        Color corErro = TemaManager.getErro();

        mainPanel.setBackground(fundoJanela);
        painelCardsContainer.setBackground(fundoBotao);
        tituloLabel.setForeground(corPrimaria);

        if (TemaManager.isDarkMode()) {
            btnToggleTheme.setText("🌙 Modo Escuro");
            btnToggleTheme.setBackground(corPrimaria.darker());
            btnToggleTheme.setForeground(corTexto);
        } else {
            btnToggleTheme.setText("☀ Modo Claro");
            btnToggleTheme.setBackground(fundoBotao);
            btnToggleTheme.setForeground(Color.BLACK);
        }

        JButton[] botoes = {btnVeiculos, btnTipos, btnMov, btnRelatorios, btnSair};

        for (JButton btn : botoes) {

            String titulo = (String) btn.getClientProperty("cleanTitle");
            String subtitulo = (String) btn.getClientProperty("cleanSubtitle");

            Color cor = btn.getActionCommand().equals("Sair") ? corErro : corPrimaria;

            btn.setBackground(fundoBotao);
            btn.setBorder(BorderFactory.createLineBorder(cor, 2));

            btn.setText(
                    "<html><center><b><font color='" + toHex(cor) + "' size='+1'>" +
                            titulo +
                            "</font></b><br><font size='-1'>" +
                            subtitulo +
                            "</font></center></html>"
            );
        }

        SwingUtilities.updateComponentTreeUI(this);
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X", c.getRed(), c.getGreen(), c.getBlue());
    }
}