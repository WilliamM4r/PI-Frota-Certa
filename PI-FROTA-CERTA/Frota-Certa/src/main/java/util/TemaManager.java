package util;

import java.awt.Color;

public class TemaManager {

    private static boolean darkMode = true; // true = Dark, false = Light

    public static Color getFundoJanela() {
        return darkMode ? EstiloUI.COR_FUNDO_JANELA : Color.WHITE;
    }

    public static Color getPrimaria() {
        return darkMode ? EstiloUI.COR_PRINCIPAL : new Color(70, 130, 180); // azul claro
    }

    public static Color getTexto() {
        return darkMode ? EstiloUI.COR_TEXTO_CLARO : Color.BLACK;
    }

    public static Color getErro() {
        return darkMode ? EstiloUI.COR_ERRO : new Color(200, 50, 50);
    }

    public static Color getFundoBotao() {
        return darkMode ? EstiloUI.COR_FUNDO_BOTAO_PADRAO : new Color(230, 230, 230);
    }

    public static void alternarTema() {
        darkMode = !darkMode;
    }

    public static boolean isDarkMode() {
        return darkMode;
    }
}
