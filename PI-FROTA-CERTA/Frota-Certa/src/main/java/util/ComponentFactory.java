package util;

import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Insets;

public class ComponentFactory {
    public static JButton criarCardBotao(String titulo, String subtitulo, Color corBorda, Color corFundo, Color corTextoTitulo, String actionCommand) {
        JButton button = new JButton();

        button.setLayout(new BorderLayout(5, 5));

        String htmlText = String.format(
                "<html><center><b><font color='#%s' size='+1'>%s</font></b><br><font size='-1'>%s</font></center></html>",
                Integer.toHexString(corTextoTitulo.getRGB()).substring(2), // Converte Color para código Hex para o HTML
                titulo,
                subtitulo
        );
        button.setText(htmlText);

        button.setFont(EstiloUI.FONTE_PADRAO);

        button.setBackground(corFundo);

        button.setFocusPainted(false);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(corBorda, 2),
                BorderFactory.createEmptyBorder(25, 10, 25, 10)
        ));

        button.setActionCommand(actionCommand);
        return button;
    }
}