package br.com.desafios.personagens.app;

import br.com.desafios.personagens.model.Kakashi;
import br.com.desafios.personagens.model.Naruto;
import br.com.desafios.personagens.model.Ubita;
import br.com.desafios.personagens.model.Uchila;
import br.com.desafios.personagens.services.MostrarAtribustos;
import br.com.desafios.personagens.services.MostrarPoder;

public class Main {
    public static void main(String[] args) {

        Naruto naruto = new Naruto();
        MostrarAtribustos mostrar = new MostrarAtribustos();
        MostrarPoder mostrarPoder = new MostrarPoder();

        System.out.println(mostrar.getPersonagem(naruto));
        System.out.println(naruto.aldeia());

        System.out.println(" ");

        Kakashi kakashi = new Kakashi();
        System.out.println(mostrar.getPersonagem(kakashi));

        System.out.println(" ");

        Uchila uchila = new Uchila();

        System.out.println(mostrar.getPersonagem(uchila));


        System.out.println(mostrarPoder.getExibirPoderes(naruto.poderes()));

        Ubita ubita = new  Ubita();
        System.out.println(mostrarPoder.getExibirPoderes(ubita.poderes()));
        System.out.println(ubita.sharingan());

    }
}
