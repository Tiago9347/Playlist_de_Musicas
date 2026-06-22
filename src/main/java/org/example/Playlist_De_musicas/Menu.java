package org.example.Playlist_De_musicas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);

    public void menu() {
        List<Musica> musicas = new ArrayList<>();
        {
            musicas.add(new Musica("Andorinhas", "Trio Parada Dura", 1985));
            musicas.add(new Musica("Boate Azul", "Joaquim & Manuel", 1985));
            musicas.add(new Musica("Ai Se Eu Te Pego", "Michel Teló", 2011));
        }

        System.out.println("Digite onde deseja salvar o arquivo");
        String patch = sc.nextLine();
        patch = patch + "/minha_plalist.txt";

        Musica musica = new Musica();

        musica.escreverTxT(patch, musicas);
        musica.lerTxT();
    }

}
