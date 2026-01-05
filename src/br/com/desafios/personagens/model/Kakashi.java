package br.com.desafios.personagens.model;

import br.com.desafios.personagens.interfeces.Aldeia;
import br.com.desafios.personagens.interfeces.Personagem;
import br.com.desafios.personagens.interfeces.Sharingan;

public class Kakashi implements Personagem, Sharingan, Aldeia {

    private String nome;
    private int idade;
    private String aldeia;
    private ListaDePoderes poderes;

    public Kakashi() {
        this.nome = "Kakashi";
        this.idade = 30;
        this.aldeia = "Aldeia da folha";

        this.poderes = new ListaDePoderes();
        this.poderes.adicionarPoderes("Sharingan");

    }

    @Override
    public String aldeia() {
        return aldeia;
    }

    @Override
    public String nome() {
        return nome;
    }


    @Override
    public int idade() {
        return idade;
    }

    @Override
    public String sharingan() {
        return "Sharingan ativado";

    }

}

