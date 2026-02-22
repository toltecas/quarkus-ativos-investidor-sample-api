package br.com.comercio.workshop.entities;

import java.util.ArrayList;
import java.util.List;

public class Generica<T>{
    private  final ArrayList<T> elementos = new ArrayList<T>();

    public <T> int contarElementosPilha(List<T> lista){
        return 1;
    }
}
