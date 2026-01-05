package br.com.desafios.personagens.model;

import java.util.ArrayList;
import java.util.List;

public class ListaDePoderes {

     List<String> listaDePoderes = new ArrayList<>();


    public ListaDePoderes() {
    }


    public void adicionarPoderes(String poder) {
        listaDePoderes.add(poder);
    }

    public String getListaDePoderes() {
        return listaDePoderes.toString();
    }

}
