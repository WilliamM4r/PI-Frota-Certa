package app;

import javax.swing.SwingUtilities;

import controller.VeiculoController;
import controller.TipoDespesaController;
import controller.MovimentacaoController;
import view.MenuPrincipalView;

public class MainApp {

    public static void main(String[] args) {

        VeiculoController veiculoController = new VeiculoController();
        TipoDespesaController tipoDespesaController = new TipoDespesaController();
        MovimentacaoController movimentacaoController = new MovimentacaoController();

        SwingUtilities.invokeLater(() -> {

            MenuPrincipalView menu = new MenuPrincipalView(
                    veiculoController,
                    tipoDespesaController,
                    movimentacaoController
            );

            menu.setVisible(true);
        });
    }
}
