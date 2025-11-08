package com.cola;
import java.util.LinkedList;
import java.util.List;

public class Cola {
    private List<String> alumnos = new LinkedList<String>();

    public void adicionar (String alumno) {
        alumnos.add(alumno);
    }

    public String remover () {
        return alumnos.remove(0);
    }

    public boolean vacio () {
        return alumnos.isEmpty();
    }

    @Override
    public String toString() {
        return alumnos.toString();
    }
}
