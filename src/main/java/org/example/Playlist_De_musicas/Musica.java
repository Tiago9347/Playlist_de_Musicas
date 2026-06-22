package org.example.Playlist_De_musicas;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Musica {
    private String titulo;
    private String artista;
    private int anoLancamento;
    String patch = "src/main/java/Playlist_De_musicas/minha_plalist.txt";

    public Musica(String titulo, String artista, int anoLancamento) {
        this.titulo = titulo;
        this.artista = artista;
        this.anoLancamento = anoLancamento;
    }

    public Musica(){

    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void escreverTxT(String patch, List<Musica> listaMusicas) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(patch, true))){
            for (Musica m:listaMusicas) {
                bw.write(m.toString());
                bw.newLine();
            }
        }catch (IOException e) {
            System.out.println("Erro, esa pasta não existe"+e.getMessage());
        }
    }
    public void lerTxT() {
        File file = new File(patch);
        Scanner sc = null;
        try{
            sc = new Scanner(file);
            System.out.println("===== MUSICAS SALVAS NA PLAYIST =====");
            while (sc.hasNextLine()) {
            String linha = sc.nextLine();
                System.out.println(linha);
            }
        }catch (IOException e) {
            System.out.println("Erro ao ler o arquivo" +e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Titulo: "+getTitulo()+" Artista: "+getArtista()+" Ano"+getAnoLancamento();
    }
}
