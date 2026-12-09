package Estrcuturas;

import Datos.Reservacion;

public class NodoLDC {
    private Reservacion dato;
    private NodoLDC siguiente;
    private NodoLDC anterior;

    public NodoLDC(Reservacion dato) {
        this.dato = dato;
        this.siguiente = null; 
        this.anterior = null;
    }

    public Reservacion getDato() {
        return dato;
    }

    public void setDato(Reservacion dato) {
        this.dato = dato;
    }

    public NodoLDC getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLDC siguiente) {
        this.siguiente = siguiente;
    }

    public NodoLDC getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoLDC anterior) {
        this.anterior = anterior;
    }
    
    
}
