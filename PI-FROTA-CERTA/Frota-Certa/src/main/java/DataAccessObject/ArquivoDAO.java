package DataAccessObject;

import java.io.*;

public class ArquivoDAO {

    public static void salvarDados(Object objeto, String nomeArquivo) {
        try (FileOutputStream fos = new FileOutputStream(nomeArquivo);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(objeto);
            System.out.println("Dados salvos com sucesso no arquivo: " + nomeArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao salvar dados no arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }

    public static Object lerDados(String nomeArquivo) {
        try (FileInputStream fis = new FileInputStream(nomeArquivo);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            return ois.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo " + nomeArquivo + " não encontrado. Inicializando lista vazia.");
            return null;

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar dados do arquivo " + nomeArquivo + ": " + e.getMessage());
            return null;
        }
    }
}