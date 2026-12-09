package Rutinas;

import Datos.Espacio;
import Datos.Reservacion;
import Datos.Usuario;
import Estrcuturas.NodoLDC;
import Datos.Ingreso;
import javax.swing.JOptionPane;

public class RutinaLDC {

    private NodoLDC cabeza;
    private RutinaABB historial;

    public RutinaLDC() {
        this.cabeza = null;
        this.historial = new RutinaABB();
    }

    public RutinaABB getHistorial() {
        return historial;
    }

    public boolean esVacia() {
        if (cabeza == null) {
            return true;
        } else {
            return false;
        }
    }

    public NodoLDC getCabeza() {
        return cabeza;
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

    public Reservacion buscarReservacion(String id) {
        if (!esVacia()) {
            NodoLDC aux = cabeza;
            do {
                if (aux.getDato().getIdReservacion().equals(id)) {
                    return aux.getDato();
                }
                aux = aux.getSiguiente();
            } while (aux != cabeza);
        }
        return null;
    }

    private int calcularTarifa(Espacio e) {
        if (e.getCapacidad() <= 4) {
            return 5000;
        } else if (e.getCapacidad() <= 10) {
            return 10000;
        } else {
            return 20000;
        }
    }

    private boolean espacioOcupado(String codigoEspacio, String fecha, int horaInicio, int horaFin, String idIgnorar) {
        if (!esVacia()) {
            NodoLDC aux = cabeza;
            do {
                Reservacion r = aux.getDato();
                if (r.getCodigoEspacio().equals(codigoEspacio) && r.getFecha().equals(fecha)
                        && !r.getIdReservacion().equals(idIgnorar)) {
                    int inicioR = Integer.parseInt(r.getHoraInicio());
                    int finR = Integer.parseInt(r.getHoraFin());
                    if (horaInicio < finR && inicioR < horaFin) {
                        return true;
                    }
                }
                aux = aux.getSiguiente();
            } while (aux != cabeza);
        }
        return false;
    }

    public void registrarReservacion(RutinaLES usuarios, RutinaLSC espacios) {
        Reservacion r = new Reservacion();
        r.setIdReservacion(JOptionPane.showInputDialog("Digite el código de la reservación:"));
        r.setIdUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario:"));
        r.setCodigoEspacio(JOptionPane.showInputDialog("Digite el código del espacio:"));

        if (r.getIdReservacion() == null || r.getIdUsuario() == null || r.getCodigoEspacio() == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        if (r.getIdReservacion().equals("") || r.getIdUsuario().equals("") || r.getCodigoEspacio().equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        if (buscarReservacion(r.getIdReservacion()) != null) {
            JOptionPane.showMessageDialog(null, "¡Ya existe una reservación con ese código!");
            return;
        }
        Usuario u = usuarios.buscarUsuario(r.getIdUsuario());
        if (u == null) {
            JOptionPane.showMessageDialog(null, "¡El usuario no existe!");
            return;
        }
        if (!u.getEstado().equals("Activo")) {
            JOptionPane.showMessageDialog(null, "¡El usuario está inactivo!");
            return;
        }
        Espacio e = espacios.buscarEspacio(r.getCodigoEspacio());
        if (e == null) {
            JOptionPane.showMessageDialog(null, "¡El espacio no existe!");
            return;
        }
        if (!e.getEstado().equals("Activo")) {
            JOptionPane.showMessageDialog(null, "¡El espacio está inactivo!");
            return;
        }

        int dia;
        int mes;
        int anio;
        int horaInicio;
        int horaFin;
        try {
            dia = Integer.parseInt(JOptionPane.showInputDialog("Digite el día:"));
            mes = Integer.parseInt(JOptionPane.showInputDialog("Digite el mes:"));
            anio = Integer.parseInt(JOptionPane.showInputDialog("Digite el año:"));
            horaInicio = Integer.parseInt(JOptionPane.showInputDialog("Digite la hora de inicio (0 a 23):"));
            horaFin = Integer.parseInt(JOptionPane.showInputDialog("Digite la hora de fin (1 a 24):"));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "¡Debe digitar un número válido!");
            return;
        }
        if (anio < 2000 || mes < 1 || mes > 12 || dia < 1 || dia > 31
                || (mes == 2 && dia > 29)
                || ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30)) {
            JOptionPane.showMessageDialog(null, "¡La fecha no es válida!");
            return;
        }
        if (horaInicio < 0 || horaInicio > 23 || horaFin < 1 || horaFin > 24 || horaFin <= horaInicio) {
            JOptionPane.showMessageDialog(null, "¡El horario no es válido! La hora de fin debe ser mayor que la de inicio.");
            return;
        }
        r.setFecha(dia + "/" + mes + "/" + anio);
        if (espacioOcupado(r.getCodigoEspacio(), r.getFecha(), horaInicio, horaFin, "")) {
            JOptionPane.showMessageDialog(null, "¡El espacio ya está reservado en ese horario!");
            return;
        }

        r.setHoraInicio("" + horaInicio);
        r.setHoraFin("" + horaFin);
        r.setHorasReservadas(horaFin - horaInicio);
        r.setCostoTotal(r.getHorasReservadas() * calcularTarifa(e));

        NodoLDC nuevo = new NodoLDC(r);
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

        if (historial != null) {
            historial.insertarReservacion(r);
        }

        Ingreso ingreso = new Ingreso();
        ingreso.setFecha(r.getFecha());
        ingreso.setTotalIngreso(r.getCostoTotal());
        RutinaFinanciera financiera = new RutinaFinanciera();
        financiera.registrarIngreso(ingreso);

        JOptionPane.showMessageDialog(null, "¡Reservación registrada correctamente!\nHoras: " + r.getHorasReservadas()
                + "\nCosto total: ₡" + (int) r.getCostoTotal());
    }

    public void modificarReservacion(RutinaLSC espacios) {
        Reservacion r = buscarReservacion(JOptionPane.showInputDialog("Digite el código de la reservación a modificar:"));
        if (r != null) {
            int dia;
            int mes;
            int anio;
            int horaInicio;
            int horaFin;
            try {
                dia = Integer.parseInt(JOptionPane.showInputDialog("Digite el nuevo día:"));
                mes = Integer.parseInt(JOptionPane.showInputDialog("Digite el nuevo mes:"));
                anio = Integer.parseInt(JOptionPane.showInputDialog("Digite el nuevo año:"));
                horaInicio = Integer.parseInt(JOptionPane.showInputDialog("Digite la nueva hora de inicio (0 a 23):"));
                horaFin = Integer.parseInt(JOptionPane.showInputDialog("Digite la nueva hora de fin (1 a 24):"));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "¡Debe digitar un número válido!");
                return;
            }
            if (anio < 2000 || mes < 1 || mes > 12 || dia < 1 || dia > 31
                    || (mes == 2 && dia > 29)
                    || ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30)) {
                JOptionPane.showMessageDialog(null, "¡La fecha no es válida!");
                return;
            }
            if (horaInicio < 0 || horaInicio > 23 || horaFin < 1 || horaFin > 24 || horaFin <= horaInicio) {
                JOptionPane.showMessageDialog(null, "¡El horario no es válido! La hora de fin debe ser mayor que la de inicio.");
                return;
            }
            String fecha = dia + "/" + mes + "/" + anio;
            if (espacioOcupado(r.getCodigoEspacio(), fecha, horaInicio, horaFin, r.getIdReservacion())) {
                JOptionPane.showMessageDialog(null, "¡El espacio ya está reservado en ese horario!");
                return;
            }

            Espacio e = espacios.buscarEspacio(r.getCodigoEspacio());
            r.setFecha(fecha);
            r.setHoraInicio("" + horaInicio);
            r.setHoraFin("" + horaFin);
            r.setHorasReservadas(horaFin - horaInicio);
            r.setCostoTotal(r.getHorasReservadas() * calcularTarifa(e));
            JOptionPane.showMessageDialog(null, "¡Reservación modificada correctamente!\nHoras: " + r.getHorasReservadas()
                    + "\nCosto total: ₡" + (int) r.getCostoTotal());
        } else {
            JOptionPane.showMessageDialog(null, "¡Reservación no encontrada!");
        }
    }

    public void cancelarReservacion() {
        if (!esVacia()) {
            String id = JOptionPane.showInputDialog("Digite el código de la reservación a cancelar:");
            NodoLDC actual = cabeza;
            do {
                if (actual.getDato().getIdReservacion().equals(id)) {
                    if (actual.getSiguiente() == actual) {
                        cabeza = null;
                    } else {
                        actual.getAnterior().setSiguiente(actual.getSiguiente());
                        actual.getSiguiente().setAnterior(actual.getAnterior());
                        if (actual == cabeza) {
                            cabeza = actual.getSiguiente();
                        }
                    }
                    JOptionPane.showMessageDialog(null, "¡Reservación cancelada correctamente!");
                    return;
                }
                actual = actual.getSiguiente();
            } while (actual != cabeza);
            JOptionPane.showMessageDialog(null, "¡Reservación no encontrada!");
        } else {
            JOptionPane.showMessageDialog(null, "¡No hay reservaciones, lista vacía!");
        }
    }

    public void mostrarAdelante() {
        if (!esVacia()) {
            String s = "";
            NodoLDC aux = cabeza;
            do {
                s = s + "Código: " + aux.getDato().getIdReservacion()
                        + "\nUsuario: " + aux.getDato().getIdUsuario()
                        + "\nEspacio: " + aux.getDato().getCodigoEspacio()
                        + "\nFecha: " + aux.getDato().getFecha()
                        + "\nHorario: " + aux.getDato().getHoraInicio() + ":00 a " + aux.getDato().getHoraFin() + ":00"
                        + "\nHoras: " + aux.getDato().getHorasReservadas()
                        + "\nCosto: ₡" + aux.getDato().getCostoTotal()
                        + "\n----------------------\n";
                aux = aux.getSiguiente();
            } while (aux != cabeza);
            JOptionPane.showMessageDialog(null, "Reservaciones (hacia adelante): \n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, lista vacía!");
        }
    }

    public void mostrarAtras() {
        if (!esVacia()) {
            String s = "";
            NodoLDC aux = cabeza.getAnterior();
            do {
                s = s + "Código: " + aux.getDato().getIdReservacion()
                        + "\nUsuario: " + aux.getDato().getIdUsuario()
                        + "\nEspacio: " + aux.getDato().getCodigoEspacio()
                        + "\nFecha: " + aux.getDato().getFecha()
                        + "\nHorario: " + aux.getDato().getHoraInicio() + ":00 a " + aux.getDato().getHoraFin() + ":00"
                        + "\nHoras: " + aux.getDato().getHorasReservadas()
                        + "\nCosto: ₡" + aux.getDato().getCostoTotal()
                        + "\n----------------------\n";
                aux = aux.getAnterior();
            } while (aux != cabeza.getAnterior());
            JOptionPane.showMessageDialog(null, "Reservaciones (hacia atrás): \n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, lista vacía!");
        }
    }
}
