package util;

import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.File;

public class ArquivoUtil {

    public static void criarArquivo(String caminho) throws IOException {
        File arquivo = new File(caminho);
        arquivo.createNewFile();
    }
    public static void escreverArquivo(String caminho, String conteudo) throws IOException {
        FileWriter escritor = new FileWriter(caminho, true);
        escritor.write(conteudo + "\n");
        escritor.close();
    }
    public static void lerArquivo(String caminho) throws IOException {
        BufferedReader leitor = new BufferedReader(new FileReader(caminho));

    String linha;

    while((linha = leitor.readLine()) != null) {
        System.out.println(linha);
    }
    leitor.close();
    }
}
