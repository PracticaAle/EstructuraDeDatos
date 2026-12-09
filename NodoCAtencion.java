package Estrcuturas;

import Datos.SolicitudAtencion;


public class NodoCAtencion {

    private SolicitudAtencion elemento;
    private NodoCAtencion siguiente;

    public NodoCAtencion() {
        siguiente = null;
    }

    public SolicitudAtencion getElemento() {
        return elemento;
    }

    public void setElemento(SolicitudAtencion elemento) {
        this.elemento = elemento;
    }

    public NodoCAtencion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCAtencion siguiente) {
        this.siguiente = siguiente;
    }
}
