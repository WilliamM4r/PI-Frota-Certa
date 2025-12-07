package util;



import java.awt.Color;

import java.awt.Font;



public final class EstiloUI {




    public static final Color COR_PRINCIPAL = new Color(45, 182, 15); // #5C2098



    public static final Color COR_FUNDO_JANELA = new Color(0, 0, 0);

    public static final Color COR_FUNDO_BOTAO_PADRAO = new Color(0, 0, 0);

    public static final Color COR_BORDA = COR_PRINCIPAL;

    public static final Color COR_ERRO = new Color(255, 0, 0);



    public static final Color COR_TEXTO_CLARO = Color.WHITE;



    public static final Color COR_TEXTO_DESTAQUE = COR_PRINCIPAL;



    public static final String NOME_FONTE = "SansSerif";

    public static final Font FONTE_TITULO_PRINCIPAL = new Font(NOME_FONTE, Font.BOLD, 32);

    public static final Font FONTE_TITULO_SECAO = new Font(NOME_FONTE, Font.BOLD, 18);

    public static final Font FONTE_BOTAO = new Font(NOME_FONTE, Font.BOLD, 14);

    public static final Font FONTE_PADRAO = new Font(NOME_FONTE, Font.PLAIN, 12);



    private EstiloUI() {

    }

}