/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Rutinas;

import Estrcuturas.NodoLDC;
import Estrcuturas.NodoLES;
import Estrcuturas.NodoLSC;
import javax.swing.JOptionPane;

/**
 *
 * @author rueda
 */
public class RutinaReportes {

    public void reporteUsuarios(RutinaLES usuarios) {
        if (!usuarios.esVacia()) {
            int total = 0;
            int activos = 0;
            int inactivos = 0;
            NodoLES aux = usuarios.getInicio();
            while (aux != null) {
                total++;
                if (aux.getElemento().getEstado().equals("Activo")) {
                    activos++;
                } else {
                    inactivos++;
                }
                aux = aux.getSiguiente();
            }
            String tipos = "";
            NodoLES actual = usuarios.getInicio();
            while (actual != null) {
                boolean repetido = false;
                NodoLES previo = usuarios.getInicio();
                while (previo != actual) {
                    if (previo.getElemento().getTipoUsuario().equals(actual.getElemento().getTipoUsuario())) {
                        repetido = true;
                    }
                    previo = previo.getSiguiente();
                }
                if (!repetido) {
                    int cantidad = 0;
                    aux = usuarios.getInicio();
                    while (aux != null) {
                        if (aux.getElemento().getTipoUsuario().equals(actual.getElemento().getTipoUsuario())) {
                            cantidad++;
                        }
                        aux = aux.getSiguiente();
                    }
                    tipos = tipos + "   " + actual.getElemento().getTipoUsuario() + ": " + cantidad + "\n";
                }
                actual = actual.getSiguiente();
            }
            JOptionPane.showMessageDialog(null, "***REPORTE DE USUARIOS***\n\n"
                    + "Usuarios registrados: " + total
                    + "\nUsuarios activos: " + activos
                    + "\nUsuarios inactivos: " + inactivos
                    + "\n\nUsuarios por tipo:\n" + tipos);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede generar el reporte, no hay usuarios!");
        }
    }

    public int reservacionesDelEspacio(RutinaLDC reservaciones, String codigo) {
        int cantidad = 0;
        if (!reservaciones.esVacia()) {
            NodoLDC aux = reservaciones.getCabeza();
            do {
                if (aux.getDato().getCodigoEspacio().equals(codigo)) {
                    cantidad++;
                }
                aux = aux.getSiguiente();
            } while (aux != reservaciones.getCabeza());
        }
        return cantidad;
    }

    public int horasDelEspacio(RutinaLDC reservaciones, String codigo) {
        int horas = 0;
        if (!reservaciones.esVacia()) {
            NodoLDC aux = reservaciones.getCabeza();
            do {
                if (aux.getDato().getCodigoEspacio().equals(codigo)) {
                    horas = horas + aux.getDato().getHorasReservadas();
                }
                aux = aux.getSiguiente();
            } while (aux != reservaciones.getCabeza());
        }
        return horas;
    }

    public void reporteEspacios(RutinaLSC espacios, RutinaLDC reservaciones) {
        if (!espacios.esVacia()) {
            int total = 0;
            int activos = 0;
            int inactivos = 0;
            int ocupados = 0;
            int disponibles = 0;
            String detalle = "";
            String masUsado = "Ninguno";
            int mayor = 0;
            NodoLSC aux = espacios.getInicio();
            do {
                total++;
                int cantidad = reservacionesDelEspacio(reservaciones, aux.getElemento().getCodigo());
                int horas = horasDelEspacio(reservaciones, aux.getElemento().getCodigo());
                if (aux.getElemento().getEstado().equals("Activo")) {
                    activos++;
                    if (cantidad > 0) {
                        ocupados++;
                    } else {
                        disponibles++;
                    }
                } else {
                    inactivos++;
                }
                if (cantidad > mayor) {
                    mayor = cantidad;
                    masUsado = aux.getElemento().getNombre();
                }
                detalle = detalle + "   " + aux.getElemento().getCodigo() + " - " + aux.getElemento().getNombre()
                        + " (" + aux.getElemento().getEstado() + "): " + cantidad
                        + " reservaciones, " + horas + " horas\n";
                aux = aux.getSiguiente();
            } while (aux != espacios.getInicio());
            JOptionPane.showMessageDialog(null, "***REPORTE DE ESPACIOS***\n\n"
                    + "Espacios registrados: " + total
                    + "\nEspacios activos: " + activos
                    + "\nEspacios inactivos: " + inactivos
                    + "\nEspacios ocupados (con reservaciones): " + ocupados
                    + "\nEspacios disponibles (sin reservaciones): " + disponibles
                    + "\nEspacio más utilizado: " + masUsado
                    + "\n\nUtilización por espacio:\n" + detalle);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede generar el reporte, no hay espacios!");
        }
    }

    public void reporteReservaciones(RutinaLDC reservaciones) {
        if (!reservaciones.esVacia()) {
            int total = 0;
            int horas = 0;
            double ingresos = 0;
            double mayorCosto = 0;
            String idMayor = "";
            NodoLDC aux = reservaciones.getCabeza();
            do {
                total++;
                horas = horas + aux.getDato().getHorasReservadas();
                ingresos = ingresos + aux.getDato().getCostoTotal();
                if (aux.getDato().getCostoTotal() > mayorCosto) {
                    mayorCosto = aux.getDato().getCostoTotal();
                    idMayor = aux.getDato().getIdReservacion();
                }
                aux = aux.getSiguiente();
            } while (aux != reservaciones.getCabeza());
            JOptionPane.showMessageDialog(null, "***REPORTE DE RESERVACIONES***\n\n"
                    + "Reservaciones realizadas: " + total
                    + "\nHoras reservadas en total: " + horas
                    + "\nIngresos por reservaciones: ₡" + ingresos
                    + "\nCosto promedio por reservación: ₡" + (int) (ingresos / total)
                    + "\nReservación de mayor costo: " + idMayor + " (₡" + mayorCosto + ")");
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede generar el reporte, no hay reservaciones!");
        }
    }

    public void reporteIngresosDiarios(RutinaLDC reservaciones) {
        if (!reservaciones.esVacia()) {
            int dias = 0;
            double acumulado = 0;
            double mayorIngreso = 0;
            String mejorDia = "";
            String detalle = "";
            NodoLDC actual = reservaciones.getCabeza();
            do {
                boolean repetido = false;
                NodoLDC previo = reservaciones.getCabeza();
                while (previo != actual) {
                    if (previo.getDato().getFecha().equals(actual.getDato().getFecha())) {
                        repetido = true;
                    }
                    previo = previo.getSiguiente();
                }
                if (!repetido) {
                    double ingresoDia = 0;
                    int cantidad = 0;
                    NodoLDC aux = reservaciones.getCabeza();
                    do {
                        if (aux.getDato().getFecha().equals(actual.getDato().getFecha())) {
                            ingresoDia = ingresoDia + aux.getDato().getCostoTotal();
                            cantidad++;
                        }
                        aux = aux.getSiguiente();
                    } while (aux != reservaciones.getCabeza());
                    dias++;
                    acumulado = acumulado + ingresoDia;
                    if (ingresoDia > mayorIngreso) {
                        mayorIngreso = ingresoDia;
                        mejorDia = actual.getDato().getFecha();
                    }
                    detalle = detalle + "   " + actual.getDato().getFecha() + ": ₡" + ingresoDia
                            + " (" + cantidad + " reservaciones)\n";
                }
                actual = actual.getSiguiente();
            } while (actual != reservaciones.getCabeza());
            JOptionPane.showMessageDialog(null, "***REPORTE DE INGRESOS DIARIOS***\n\n"
                    + "Ingresos por día:\n" + detalle
                    + "\nDías con ingresos: " + dias
                    + "\nTotal acumulado: ₡" + acumulado
                    + "\nPromedio diario: ₡" + (int) (acumulado / dias)
                    + "\nDía de mayor ingreso: " + mejorDia + " (₡" + mayorIngreso + ")");
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede generar el reporte, no hay reservaciones!");
        }
    }

    public void reporteGeneral(RutinaLES usuarios, RutinaLSC espacios, RutinaLDC reservaciones) {
        int usuariosActivos = 0;
        int totalUsuarios = 0;
        NodoLES u = usuarios.getInicio();
        while (u != null) {
            totalUsuarios++;
            if (u.getElemento().getEstado().equals("Activo")) {
                usuariosActivos++;
            }
            u = u.getSiguiente();
        }

        int espaciosActivos = 0;
        int espaciosOcupados = 0;
        String masUsado = "Ninguno";
        int mayor = 0;
        if (!espacios.esVacia()) {
            NodoLSC e = espacios.getInicio();
            do {
                int cantidad = reservacionesDelEspacio(reservaciones, e.getElemento().getCodigo());
                if (e.getElemento().getEstado().equals("Activo")) {
                    espaciosActivos++;
                    if (cantidad > 0) {
                        espaciosOcupados++;
                    }
                }
                if (cantidad > mayor) {
                    mayor = cantidad;
                    masUsado = e.getElemento().getNombre();
                }
                e = e.getSiguiente();
            } while (e != espacios.getInicio());
        }

        int totalReservaciones = 0;
        int horas = 0;
        double ingresos = 0;
        if (!reservaciones.esVacia()) {
            NodoLDC r = reservaciones.getCabeza();
            do {
                totalReservaciones++;
                horas = horas + r.getDato().getHorasReservadas();
                ingresos = ingresos + r.getDato().getCostoTotal();
                r = r.getSiguiente();
            } while (r != reservaciones.getCabeza());
        }

        int ocupacion = 0;
        if (espaciosActivos > 0) {
            ocupacion = (espaciosOcupados * 100) / espaciosActivos;
        }
        double promedio = 0;
        if (totalReservaciones > 0) {
            promedio = ingresos / totalReservaciones;
        }
        JOptionPane.showMessageDialog(null, "***REPORTE GENERAL DEL COWORKING***\n\n"
                + "Usuarios: " + totalUsuarios + " (" + usuariosActivos + " activos)"
                + "\nEspacios activos: " + espaciosActivos
                + "\nEspacios ocupados: " + espaciosOcupados + " (" + ocupacion + "% de ocupación)"
                + "\nEspacio más utilizado: " + masUsado
                + "\nReservaciones realizadas: " + totalReservaciones
                + "\nHoras reservadas: " + horas
                + "\nIngresos totales: ₡" + ingresos
                + "\nIngreso promedio por reservación: ₡" + (int) promedio);
    }
}