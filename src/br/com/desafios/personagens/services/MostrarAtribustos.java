package br.com.desafios.personagens.services;

import br.com.desafios.personagens.interfeces.Personagem;

public class MostrarAtribustos {
    public String getPersonagem(Personagem personagem) {

        return String.format("Nome: %s%nIdade: %d%n",
                personagem.nome(),
                personagem.idade()
        );
    }
}
