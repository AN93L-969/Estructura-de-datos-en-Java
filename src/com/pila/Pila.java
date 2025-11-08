package com.pila;
import java.util.LinkedList;
import java.util.List;

public class Pila {
    private List<String> nombres = new LinkedList<String>();

    public void insertar (String nombre) {
        nombres.add(nombre);
    }

    public String remove () {
        return nombres.remove(nombres.size() - 1);
    }

    public boolean vacia () {
        //Primer metodo para corroborar si la pila esta vacia
        return nombres.size() == 0;

        //Segunda forma utilizando la función que trae integrada LinkedList
        //return nombres.isEmpty();
    }

    @Override
    public String toString () {
        return nombres.toString();
    }
}
