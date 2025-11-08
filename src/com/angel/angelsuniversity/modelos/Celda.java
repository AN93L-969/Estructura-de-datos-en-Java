package com.angel.angelsuniversity.modelos;

public class Celda {
    private Object elemento;
    private Celda proximo;
    private Celda anterior;

    public Celda(Object elemento, Celda proximo) {
        this.elemento = elemento;
        this.proximo = proximo;
    }

    public Celda(Object elemento) {
        this(elemento, null);
    }

    public Object getElemento() {
        return elemento;
    }

    public Celda getAnterior() {
        return anterior;
    }

    public void setAnterior(Celda anterior) {
        this.anterior = anterior;
    }

    public Celda getProximo() {
        return proximo;
    }

    public void setProximo(Celda proximo) {
        this.proximo = proximo;
    }
}
