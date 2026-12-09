package Estrcuturas;

import Datos.Usuario;

public class NodoLES {

    private Usuario elemento;
    private NodoLES siguiente;

    public NodoLES() {
        this.siguiente = null;
    }

    public Usuario getElemento() {
        return elemento;
    }

    public void setElemento(Usuario elemento) {
        this.elemento = elemento;
    }

    public NodoLES getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLES siguiente) {
        this.siguiente = siguiente;
    }
}

