package Estrcuturas;

import Datos.Reservacion;

public class NodoABB {

    private Reservacion elemento;
    private NodoABB izquierdo;
    private NodoABB derecho;

    public NodoABB() {
        this.elemento = null;
        this.izquierdo = null;
        this.derecho = null;
    }

    public Reservacion getElemento() {
        return elemento;
    }

    public void setElemento(Reservacion elemento) {
        this.elemento = elemento;
    }

    public NodoABB getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoABB izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoABB getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoABB derecho) {
        this.derecho = derecho;
    }

}
