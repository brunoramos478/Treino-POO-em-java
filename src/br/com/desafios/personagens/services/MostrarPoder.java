package br.com.desafios.personagens.services;

import br.com.desafios.personagens.model.ListaDePoderes;

public class MostrarPoder {
    public String getExibirPoderes(ListaDePoderes poderes) {
        return String.format("Poderes: %s", poderes.getListaDePoderes());
    }
}

