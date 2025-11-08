package com.angelsuniversity.principal;

import com.angel.angelsuniversity.modelos.Alumno;
import com.angel.angelsuniversity.modelos.Vector;

import java.util.List;

public class VectorTest {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Juan");
        Alumno a2 = new Alumno("Jose");
        Alumno a3 = new Alumno("Danilo");
        Vector lista = new Vector();


        System.out.println(lista.tamanio());
        lista.adicionar(a1);
        System.out.println(lista.tamanio());
        lista.adicionar(a2);
        System.out.println(lista.tamanio());
        lista.adicionarEnCualquierPosicion(1, a3);
        System.out.println(lista.tamanio());
        System.out.println(lista);
        System.out.println(lista.contiene(a3));
        lista.remover(1);
        System.out.println(lista);
        Alumno x = lista.obtener(0);
        System.out.println(x);

        for (int i = 0; i < 300; i++) {
            Alumno y = new Alumno("Angel" + i);
            lista.adicionar(y);
        }

        System.out.println(lista);
    }
}
