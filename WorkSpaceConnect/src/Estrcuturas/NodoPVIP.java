package Estrcuturas;

import Datos.SolicitudVIP;

public class NodoPVIP {

    private SolicitudVIP elemento;
    private NodoPVIP siguiente;

    public NodoPVIP() {
        this.siguiente = null;
    }

    public SolicitudVIP getElemento() {
        return elemento;
    }

    public void setElemento(SolicitudVIP elemento) {
        this.elemento = elemento;
    }

    public NodoPVIP getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPVIP siguiente) {
        this.siguiente = siguiente;
    }
}
