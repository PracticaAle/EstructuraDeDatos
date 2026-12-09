package Rutinas;

import Datos.Reservacion;
import Estrcuturas.NodoABB;
import javax.swing.JOptionPane;

public class RutinaABB {

    private NodoABB raiz;

    public RutinaABB() {
        this.raiz = null;
    }

    public boolean esVacio() {
        if (raiz == null) {
            return true;
        } else {
            return false;
        }
    }

    public void insertarReservacion(Reservacion r) {
        if (r != null) {
            raiz = insertarRecursivo(raiz, r);
        }
    }

    private NodoABB insertarRecursivo(NodoABB actual, Reservacion r) {
        if (actual == null) {
            NodoABB nuevo = new NodoABB();
            nuevo.setElemento(r);
            return nuevo;
        }
        if (r.getIdReservacion().compareToIgnoreCase(actual.getElemento().getIdReservacion()) < 0) {
            actual.setIzquierdo(insertarRecursivo(actual.getIzquierdo(), r));
        } else if (r.getIdReservacion().compareToIgnoreCase(actual.getElemento().getIdReservacion()) > 0) {
            actual.setDerecho(insertarRecursivo(actual.getDerecho(), r));
        }
        return actual;
    }

    public void buscarPorCodigo() {
        if (!esVacio()) {
            String codigo = JOptionPane.showInputDialog("Digite el código de la reservación a buscar:");
            if (codigo != null && !codigo.equals("")) {
                Reservacion r = buscarCodigoRecursivo(raiz, codigo);
                if (r != null) {
                    JOptionPane.showMessageDialog(null, "Reservación encontrada:\n"
                            + "Código: " + r.getIdReservacion()
                            + "\nUsuario: " + r.getIdUsuario()
                            + "\nEspacio: " + r.getCodigoEspacio()
                            + "\nFecha: " + r.getFecha()
                            + "\nHorario: " + r.getHoraInicio() + ":00 a " + r.getHoraFin() + ":00"
                            + "\nHoras: " + r.getHorasReservadas()
                            + "\nCosto: ₡" + r.getCostoTotal());
                } else {
                    JOptionPane.showMessageDialog(null, "¡No se encontró una reservación con ese código!");
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private Reservacion buscarCodigoRecursivo(NodoABB actual, String codigo) {
        if (actual == null) {
            return null;
        }
        int cmp = codigo.compareToIgnoreCase(actual.getElemento().getIdReservacion());
        if (cmp == 0) {
            return actual.getElemento();
        } else if (cmp < 0) {
            return buscarCodigoRecursivo(actual.getIzquierdo(), codigo);
        } else {
            return buscarCodigoRecursivo(actual.getDerecho(), codigo);
        }
    }

    public void buscarPorFecha() {
        if (!esVacio()) {
            String fecha = JOptionPane.showInputDialog("Digite la fecha a buscar (d/m/aaaa):");
            if (fecha != null && !fecha.equals("")) {
                String resultado = buscarFechaRecursivo(raiz, fecha);
                if (!resultado.equals("")) {
                    JOptionPane.showMessageDialog(null, "Reservaciones en la fecha " + fecha + ":\n\n" + resultado);
                } else {
                    JOptionPane.showMessageDialog(null, "¡No hay reservaciones registradas en esa fecha!");
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private String buscarFechaRecursivo(NodoABB actual, String fecha) {
        if (actual == null) {
            return "";
        }
        String s = "";
        s = s + buscarFechaRecursivo(actual.getIzquierdo(), fecha);
        if (actual.getElemento().getFecha().equals(fecha)) {
            Reservacion r = actual.getElemento();
            s = s + "Código: " + r.getIdReservacion()
                    + "\nUsuario: " + r.getIdUsuario()
                    + "\nEspacio: " + r.getCodigoEspacio()
                    + "\nFecha: " + r.getFecha()
                    + "\nHorario: " + r.getHoraInicio() + ":00 a " + r.getHoraFin() + ":00"
                    + "\nHoras: " + r.getHorasReservadas()
                    + "\nCosto: ₡" + r.getCostoTotal()
                    + "\n----------------------\n";
        }
        s = s + buscarFechaRecursivo(actual.getDerecho(), fecha);
        return s;
    }

    public void inOrden() {
        if (!esVacio()) {
            JOptionPane.showMessageDialog(null, "Recorrido Inorden:\n\n" + inOrdenRecursivo(raiz));
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private String inOrdenRecursivo(NodoABB actual) {
        if (actual == null) {
            return "";
        }
        return inOrdenRecursivo(actual.getIzquierdo())
                + formatoNodo(actual.getElemento())
                + inOrdenRecursivo(actual.getDerecho());
    }

    public void preOrden() {
        if (!esVacio()) {
            JOptionPane.showMessageDialog(null, "Recorrido Preorden:\n\n" + preOrdenRecursivo(raiz));
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private String preOrdenRecursivo(NodoABB actual) {
        if (actual == null) {
            return "";
        }
        return formatoNodo(actual.getElemento())
                + preOrdenRecursivo(actual.getIzquierdo())
                + preOrdenRecursivo(actual.getDerecho());
    }

    public void postOrden() {
        if (!esVacio()) {
            JOptionPane.showMessageDialog(null, "Recorrido Postorden:\n\n" + postOrdenRecursivo(raiz));
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private String postOrdenRecursivo(NodoABB actual) {
        if (actual == null) {
            return "";
        }
        return postOrdenRecursivo(actual.getIzquierdo())
                + postOrdenRecursivo(actual.getDerecho())
                + formatoNodo(actual.getElemento());
    }

    public void mostrarArbol() {
        if (!esVacio()) {
            JOptionPane.showMessageDialog(null, "Árbol de reservaciones:\n\n" + mostrarArbolRecursivo(raiz, 0));
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private String mostrarArbolRecursivo(NodoABB actual, int nivel) {
        if (actual == null) {
            return "";
        }
        String sangria = "";
        int i;
        for (i = 0; i < nivel; i++) {
            sangria = sangria + "    ";
        }
        return mostrarArbolRecursivo(actual.getDerecho(), nivel + 1)
                + sangria + "[" + actual.getElemento().getIdReservacion()
                + " - " + actual.getElemento().getFecha() + "]\n"
                + mostrarArbolRecursivo(actual.getIzquierdo(), nivel + 1);
    }

    public void estadisticas() {
        if (!esVacio()) {
            String resumen = estadisticasRecursivo(raiz);
            int total = contarRecursivo(raiz);
            double totalHoras = sumarHorasRecursivo(raiz);
            double totalIngresos = sumarIngresosRecursivo(raiz);

            JOptionPane.showMessageDialog(null, "Estadísticas de utilización de espacios:\n\n"
                    + "Total de reservaciones en historial: " + total
                    + "\nTotal de horas reservadas: " + totalHoras
                    + "\nTotal recaudado: ₡" + totalIngresos
                    + "\n\nDetalle por reservación:\n" + resumen);
        } else {
            JOptionPane.showMessageDialog(null, "¡El historial está vacío!");
        }
    }

    private int contarRecursivo(NodoABB actual) {
        if (actual == null) {
            return 0;
        }
        return 1 + contarRecursivo(actual.getIzquierdo()) + contarRecursivo(actual.getDerecho());
    }

    private int sumarHorasRecursivo(NodoABB actual) {
        if (actual == null) {
            return 0;
        }
        return actual.getElemento().getHorasReservadas()
                + sumarHorasRecursivo(actual.getIzquierdo())
                + sumarHorasRecursivo(actual.getDerecho());
    }

    private double sumarIngresosRecursivo(NodoABB actual) {
        if (actual == null) {
            return 0;
        }
        return actual.getElemento().getCostoTotal()
                + sumarIngresosRecursivo(actual.getIzquierdo())
                + sumarIngresosRecursivo(actual.getDerecho());
    }

    private String estadisticasRecursivo(NodoABB actual) {
        if (actual == null) {
            return "";
        }
        Reservacion r = actual.getElemento();
        return estadisticasRecursivo(actual.getIzquierdo())
                + "Espacio: " + r.getCodigoEspacio()
                + " | Código: " + r.getIdReservacion()
                + " | Fecha: " + r.getFecha()
                + " | Horas: " + r.getHorasReservadas()
                + " | Costo: ₡" + r.getCostoTotal() + "\n"
                + estadisticasRecursivo(actual.getDerecho());
    }

    private String formatoNodo(Reservacion r) {
        return "Código: " + r.getIdReservacion()
                + " | Usuario: " + r.getIdUsuario()
                + " | Espacio: " + r.getCodigoEspacio()
                + " | Fecha: " + r.getFecha()
                + " | Costo: ₡" + r.getCostoTotal() + "\n";
    }

}
