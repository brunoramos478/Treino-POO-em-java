package br.com.desafios.personagens.model;

import br.com.desafios.personagens.interfeces.Personagem;
import br.com.desafios.personagens.interfeces.Sharingan;

public class Ubita implements Personagem, Sharingan {
    private String nome;
    private int idade;
    private String aldeia;
    public ListaDePoderes poderes;

    public Ubita() {
        this.nome = "Ubita";
        this.idade = 24;
        this.aldeia = "Aldeia da folha";

        this.poderes = new ListaDePoderes();
        this.poderes.adicionarPoderes("Sharingan");
        this.poderes.adicionarPoderes("Rinnegan");
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public int idade() {
        return idade;
    }
    public ListaDePoderes poderes() {
        return poderes;
    }

    @Override
    public String sharingan() {
        return "Sharingan ativado";
    }
}
