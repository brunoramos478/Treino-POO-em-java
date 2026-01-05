package br.com.desafios.personagens.model;

import br.com.desafios.personagens.interfeces.Aldeia;
import br.com.desafios.personagens.interfeces.Jinchuuriki;
import br.com.desafios.personagens.interfeces.Personagem;

public class Naruto implements Personagem, Aldeia, Jinchuuriki {

    private String nome;
    private int idade;
    private String aldeia;
    private ListaDePoderes poderes;



    public Naruto() {
        this.nome = "Naruto";
        this.idade = 18;
        this.aldeia = "Aldeia da folha";

        this.poderes = new ListaDePoderes();
        this.poderes.adicionarPoderes("Jutsu dos clones");

    }


    @Override
    public String aldeia() {return aldeia;}

    @Override
    public String nome() {
        return nome;
    }

    public ListaDePoderes poderes() {
        return poderes;
    }

    @Override
    public int idade() {
        return idade;
    }


    @Override
    public String ativarModoJinchuuriki() {
        return "Jinchuuriki ativado";
    }

}
