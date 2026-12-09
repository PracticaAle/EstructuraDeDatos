package Estrcuturas;

import Datos.Espacio;

public class NodoLSC {

    private Espacio elemento;
    private NodoLSC siguiente;

    public NodoLSC() {
        this.siguiente = null;
    }

    public Espacio getElemento() {
        return elemento;
    }

    public void setElemento(Espacio elemento) {
        this.elemento = elemento;
    }

    public NodoLSC getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLSC siguiente) {
        this.siguiente = siguiente;
    }
}

