package com.angelsuniversity.principal;

import com.pila.Pila;

import java.util.Stack;

public class PilaTest {
    public static void main(String[] args) {
        Pila pila = new Pila();

        //Probando el metodo insertar de la clase pila
        pila.insertar("Mauricio");
        System.out.println(pila);
        pila.insertar("Guilherme");
        System.out.println(pila);

        //Probando el metodo remover de la clase pila
        String r1 = pila.remove();
        System.out.println(r1);
        String r2 = pila.remove();
        System.out.println(r2);
        System.out.println(pila);

        //Probando el metodo vacia de la clase pila cuando no contiene ningun elemento
        System.out.println(pila.vacia()); //Devolvera true porrque la pila no contienen ningun elemento

        //Probando el metodo vacia de la clase pila agregando un elemento previamente
        pila.insertar("Diego");
        System.out.println(pila);
        System.out.println(pila.vacia());

        //Probando los metodos de insertar y eliminar que implementa la clase de java Stack
        Stack<String> stack = new Stack<String>();

        //Ingresando elementos a la pila con los metodos que ya implementa java para la clase Stack
        stack.push("Mauricio");
        stack.push("Marcelo");
        System.out.println(stack);

        //Eliminando elementos a la pila con los metodos que ya implementa java para la clase Stack
        stack.pop();
        System.out.println(stack);

        //Probando el metodo peek de la clase Stack que simplemente devuelve el ultimo elemento ingresado a la pila
        stack.push("Marcelo");
        System.out.println(stack);
        String nombre = stack.peek();
        System.out.println(nombre);
    }
}
