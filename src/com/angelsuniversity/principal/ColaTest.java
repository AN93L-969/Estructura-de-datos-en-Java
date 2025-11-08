package com.angelsuniversity.principal;

import com.cola.Cola;

import java.util.LinkedList;
import java.util.Queue;

public class ColaTest {
    public static void main(String[] args) {
        Cola cola = new Cola();

        //Probando el metodo adicionar de la clase Cola
        cola.adicionar("mauricio");
        cola.adicionar("Guilherme");
        System.out.println(cola);

        //Probando el metodo remover de la clase Cola
        String x1 = cola.remover();
        System.out.println(x1);
        System.out.println(cola);

        //Probando el metodo vacio de la clase Cola
        System.out.println(cola.vacio());

        //Probando los metodos de insertar y eliminar que implementa la clase de java Queue
        Queue<String> colaDeJava = new LinkedList<String>();

        //Ingresando elementos a la pila con los metodos que ya implementa java para la clase Queue
        colaDeJava.add("Mauricio");
        System.out.println(colaDeJava);

        //Eliminando elementos a la pila con los metodos que ya implementa java para la clase Queue
        String x2 = colaDeJava.poll();
        System.out.println(x2);
        System.out.println(colaDeJava);
    }
}
