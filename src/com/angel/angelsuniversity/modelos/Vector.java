package com.angel.angelsuniversity.modelos;

import java.util.Arrays;

public class Vector {
    private Alumno[] alumnos = new Alumno[100];
    private int totalDeAlumnos = 0;

    public void adicionar (Alumno alumno) {
        //Recibe un alumno
        this.guardarEspacio();
        this.alumnos[totalDeAlumnos] = alumno;
        totalDeAlumnos ++;
        //for (int i = 0; i < alumnos.length; i++) {
            //if (alumnos[i] == null) {
                //alumnos[i] = alumno;
                //break;
            //}
        //}

    }

    public void adicionarEnCualquierPosicion (int posicion, Alumno alumno) {
        this.guardarEspacio();
        if (!posicionValidada(posicion)) {
            throw new IllegalArgumentException("Posición invalida!");
        }

        for (int i = totalDeAlumnos - 1; i >= posicion ; i -= 1) {
            alumnos[i+1] = alumnos[i];
        }
        alumnos[posicion] = alumno;
        totalDeAlumnos ++;
    }

    public Alumno obtener (int posicion) {
        //Recibe una posición y devuelve un alumno
        if (!posicionOcupada(posicion)) {
            throw new IllegalArgumentException("Posición invalida!");
        }
        return alumnos[posicion];
    }

    public void remover(int posicion) {
        //Eliminar por la posición
        for (int i = posicion; i < this.totalDeAlumnos; i++) {
            this.alumnos[i] = this.alumnos[i + 1];
        }
        totalDeAlumnos --;
    }

    public boolean contiene (Alumno alumno) {
        //Sabremos si el alumno esta o no esta en la lista
        for (int i = 0; i < totalDeAlumnos; i++) {
            if (alumno.equals(alumnos[i])) {
                return true;
            }
        }
        return false;
    }

    public int tamanio () {
        //Devuelve la cantidad de alumnos de la lista
        return totalDeAlumnos;
    }

    public String toString () {
        //Facilitará la impresión
        return Arrays.toString(alumnos);
    }

    private boolean posicionOcupada (int posicion) {
        return posicion >= 0 && posicion < totalDeAlumnos;
    }

    public boolean posicionValidada (int posicion) {
        return posicion >= 0 && posicion <= totalDeAlumnos;
    }

    public void guardarEspacio () {
        if (totalDeAlumnos == alumnos.length) {
            Alumno[] nuevoArray = new Alumno[alumnos.length * 2];

            for (int i = 0; i < alumnos.length; i++) {
                nuevoArray[i] = alumnos[i];
            }
             this.alumnos = nuevoArray;
        }
    }
}
