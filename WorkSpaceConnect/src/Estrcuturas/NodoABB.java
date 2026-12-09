package Estrcuturas;

import Datos.Reservacion;

public class NodoABB {

    private Reservacion elemento;
    private NodoABB enlaceIzq;
    private NodoABB enlaceDer;

    public NodoABB() {
        this.enlaceIzq = null;
        this.enlaceDer = null;
    }

    public Reservacion getElemento() {
        return elemento;
    }

    public void setElemento(Reservacion elemento) {
        this.elemento = elemento;
    }

    public NodoABB getEnlaceIzq() {
        return enlaceIzq;
    }

    public void setEnlaceIzq(NodoABB enlaceIzq) {
        this.enlaceIzq = enlaceIzq;
    }

    public NodoABB getEnlaceDer() {
        return enlaceDer;
    }

    public void setEnlaceDer(NodoABB enlaceDer) {
        this.enlaceDer = enlaceDer;
    }
}
