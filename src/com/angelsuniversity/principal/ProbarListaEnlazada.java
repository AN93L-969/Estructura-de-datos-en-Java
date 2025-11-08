package com.angelsuniversity.principal;

import com.angel.angelsuniversity.modelos.ListaEnlazada;

public class ProbarListaEnlazada {
    public static void main(String[] args) {
        ListaEnlazada lista = new ListaEnlazada();

        //Agregando elementos al inicio de la lista
        System.out.println(lista);
        lista.adicionarEnElComienzo("Mauricio");
        System.out.println(lista);
        lista.adicionarEnElComienzo("Paulo");
        System.out.println(lista);
        lista.adicionarEnElComienzo("Guilherme");
        System.out.println(lista);

        //Adicionando elementos al final
        lista.adicionar("Marcelo");
        System.out.println(lista);

        //Adicionando elementos al medio de la lista
        lista.adiciona(2, "Gabriel");
        System.out.println(lista);

        //Probando el metodo pegar de la clase ListaEnlazada
        Object x = lista.pegar(2);
        System.out.println(x);

        //Probando el metodo tamaño de la clase ListaEnlazada
        System.out.println(lista.tamanio());

        //Probando el metodo remover del comienzo de la clase ListaEnlazada
        lista.removerDelComienzo();
        System.out.println(lista);

        //Probando el metodo remover del final de la clase ListaEnlazada
        lista.removerDelFinal();
        System.out.println(lista);

        //Probando el metodo de remover en cualquier posición de la clase ListaEnlazada, antes adicionamos más nombres en la lista
        lista.adicionarEnElComienzo("Carlos");
        lista.adiciona(1, "Angel");
        System.out.println(lista);

        lista.remover(2);
        System.out.println(lista);

        //Probando el metodo contiene de la clase ListaEnlazada
        System.out.println(lista.contiene("Mauricio"));
        System.out.println(lista.contiene("Danilo"));
    }
}
