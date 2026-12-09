package Rutinas;

import Datos.Reservacion;
import Estrcuturas.NodoLDC;

public class RutinaLDC {

    private NodoLDC cabeza;

    public RutinaLDC() {
        this.cabeza = null;
    }

    public boolean esVacia() {
        if (cabeza == null) {
            return true;
        } else {
            return false;
        }
    }

    public boolean tieneReservacionesUsuario(String idUsuario) {
        if (!esVacia()) {
            NodoLDC aux = cabeza;
            do {
                if (aux.getDato().getIdUsuario().equals(idUsuario)) {
                    return true;
                }
                aux = aux.getSiguiente();
            } while (aux != cabeza);
        }
        return false;
    }

    public boolean tieneReservacionesEspacio(String codigoEspacio) {
        if (!esVacia()) {
            NodoLDC aux = cabeza;
            do {
                if (aux.getDato().getCodigoEspacio().equals(codigoEspacio)) {
                    return true;
                }
                aux = aux.getSiguiente();
            } while (aux != cabeza);
        }
        return false;
    }

    public boolean registrarReservacion(Reservacion nuevaRes) {
        NodoLDC nuevo = new NodoLDC(nuevaRes);
        if (esVacia()) {
            nuevo.setSiguiente(nuevo);
            nuevo.setAnterior(nuevo);
            cabeza = nuevo;
        } else {
            NodoLDC ultimo = cabeza.getAnterior();

            nuevo.setSiguiente(cabeza);
            nuevo.setAnterior(ultimo);
            cabeza.setAnterior(nuevo);
            ultimo.setSiguiente(nuevo);
        }
        return true;
    }

    public boolean modificarReservacion(String id, String nuevaFecha, String nuevaHoraInicio, String nuevaHoraFin, int nuevasHoras, double tarifa) {
        if (esVacia()) {
            return false;
        }

        NodoLDC actual = cabeza;
        do {
            if (actual.getDato().getIdReservacion().equals(id)) {
                actual.getDato().setFecha(nuevaFecha);
                actual.getDato().setHoraInicio(nuevaHoraInicio);
                actual.getDato().setHoraFin(nuevaHoraFin);
                actual.getDato().setHorasReservadas(nuevasHoras);
                actual.getDato().setCostoTotal(nuevasHoras * tarifa);
                return true;
            }
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return false;
    }

    public boolean cancelarReservacion(String id) {
        if (esVacia()) {
            return false;
        }

        NodoLDC actual = cabeza;
        do {
            if (actual.getDato().getIdReservacion().equals(id)) {
                if (actual.getSiguiente() == cabeza && actual.getAnterior() == cabeza) {
                    cabeza = null;
                } else {
                    actual.getAnterior().setSiguiente(actual.getSiguiente());
                    actual.getSiguiente().setAnterior(actual.getAnterior());
                    if (actual == cabeza) {
                        cabeza = actual.getSiguiente();
                    }
                }
                return true;
            }
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return false;
    }

    public String mostrarAdelante() {
        if (esVacia()) {
            return "La lista de reservaciones está vacía.";
        }

        String resultado = "";
        NodoLDC actual = cabeza;
        do {
            resultado += "ID: " + actual.getDato().getIdReservacion()
                    + " | Usuario: " + actual.getDato().getIdUsuario()
                    + " | Espacio: " + actual.getDato().getCodigoEspacio()
                    + " | Fecha: " + actual.getDato().getFecha()
                    + " | Costo: $" + actual.getDato().getCostoTotal() + "\n";
            actual = actual.getSiguiente();
        } while (actual != cabeza);

        return resultado;
    }

    public String mostrarAtras() {
        if (esVacia()) {
            return "La lista de reservaciones está vacía.";
        }

        String resultado = "";
        NodoLDC actual = cabeza.getAnterior();
        NodoLDC inicio = actual;
        do {
            resultado += "ID: " + actual.getDato().getIdReservacion()
                    + " | Usuario: " + actual.getDato().getIdUsuario()
                    + " | Espacio: " + actual.getDato().getCodigoEspacio()
                    + " | Fecha: " + actual.getDato().getFecha()
                    + " | Costo: $" + actual.getDato().getCostoTotal() + "\n";
            actual = actual.getAnterior();
        } while (actual != inicio);

        return resultado;
    }
}
