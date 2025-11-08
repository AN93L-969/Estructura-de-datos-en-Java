package com.angel.angelsuniversity.modelos;

public class ListaEnlazada {
    private Celda primera = null;
    private Celda ultima = null;
    private int totalDeElementos = 0;

    //Metodo que adiciona un elemento a la lista al comienzo de esta
    public void adicionarEnElComienzo (Object elemento) {
        if (this.totalDeElementos == 0) {
            Celda nueva = new Celda(elemento);
            this.primera = nueva;
            this.ultima = nueva;
        }else {
            Celda nueva = new Celda(elemento, this.primera);
            this.primera.setAnterior(nueva);
            this.primera = nueva;
        }

        this.totalDeElementos ++;
    }

    //Metodo que adiciona un elelemto al final de la lista
    public void adicionar (Object elemento) {
        if (totalDeElementos == 0) {
            adicionarEnElComienzo(elemento);
        } else {
            Celda nueva = new Celda(elemento);
            this.ultima.setProximo(nueva);
            nueva.setAnterior(this.ultima);
            this.ultima = nueva;
            this.totalDeElementos ++;
        }
    }

    //Metodo que adiciona un elemento en el medio de la lista
    public void adiciona (int posicion, Object elemento) {
        if (posicion == 0) {
            adicionarEnElComienzo(elemento);
        }else if (posicion == this.totalDeElementos) {
            this.adicionar(elemento);
        }else {
            Celda anterior = this.hallarCelda(posicion - 1);
            Celda proxima = anterior.getProximo();
            Celda nueva = new Celda(elemento, anterior.getProximo());
            nueva.setAnterior(anterior);
            anterior.setProximo(nueva);
            proxima.setAnterior(nueva);
            this.totalDeElementos ++;
        }
    }

    //Este metodo devuelve un booleano verdadero si la posición donde queremos ingresar el nuevo elemento existe y esta ocupada
    private boolean posicionOcupada (int posicion) {
        return posicion >= 0 && posicion < this.totalDeElementos;
    }

    //Este metodo se encarga de validar el metodo anterior y asignarle la posición seleccionada al elemento a ingresar y mover el resto de elementos
    private Celda hallarCelda (int posicion) {
        if (!posicionOcupada(posicion)) {
            throw new IllegalArgumentException("Posición inexistente!!");
        }

        Celda actual = primera;

        for (int i = 0; i < posicion; i++) {
            actual = actual.getProximo();
        }

        return actual;
    }

    //Este metodo devuelve el elemento mediante la posición que se pasa como parametro
    public Object pegar (int posicion) {
        return this.hallarCelda(posicion).getElemento();
    }

    //Este metodo remueve el primer elemento de la lista
    public void removerDelComienzo () {
        if (this.totalDeElementos == 0) {
            throw new IllegalArgumentException("La lista se encuentra vacia!!");
        }

        this.primera = this.primera.getProximo();
        this.totalDeElementos --;

        if (this.totalDeElementos == 0) {
            this.ultima = null;
        }
    }

    //Este metodo remueve el ultimo elemento de la lista
    public void removerDelFinal () {
        if (this.totalDeElementos == 1) {
            this.removerDelComienzo();
        }else {
            Celda penultima = this.ultima.getAnterior();
            penultima.setProximo(null);
            this.ultima = penultima;
            this.totalDeElementos --;
        }
    }

    //Este metodo remueve el elemento de cualquier posicion
    public void remover (int posicion) {
        if (posicion == 0) {
            this.removerDelComienzo();
        }else if (posicion == this.totalDeElementos -1) {
            this.removerDelFinal();
        }else {
            Celda anterior = this.hallarCelda(posicion - 1);
            Celda actual = anterior.getProximo();
            Celda proxima = actual.getProximo();
            anterior.setProximo(proxima);
            proxima.setAnterior(anterior);
            this.totalDeElementos --;
        }
    }

    //Este metodo devuelve el tamaño/total de elementos que contiene la lista
    public int tamanio () {
        return this.totalDeElementos;
    }

    //Este metodo escaneará toda la matriz hasta encontrar, (verdadero) o no (falso), el elemento mencionado
    public boolean contiene (Object elemento) {
        Celda actual = this.primera;

        while (actual != null) {
            if (actual.getElemento().equals(elemento)) {
                return true;
            }

            actual = actual.getProximo();
        }
        return false;
    }

    @Override
    public String toString () {
        if (this.totalDeElementos == 0) {
            return "[]";
        }

        Celda actual = primera;
        StringBuilder builder = new StringBuilder("[");

        for (int i = 0; i < totalDeElementos; i++) {
            builder.append(actual.getElemento());
            builder.append(",");
            actual = actual.getProximo();
        }

        builder.append("]");
        return builder.toString();
    }
}
