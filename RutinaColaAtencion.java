package Rutinas;

import Datos.SolicitudAtencion;
import Estrcuturas.NodoCAtencion;
import javax.swing.JOptionPane;

public class RutinaColaAtencion {

    private NodoCAtencion inicio;
    private NodoCAtencion fin;

    public RutinaColaAtencion() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean esVacia() {
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }

    public void encolar() {
        SolicitudAtencion sol = new SolicitudAtencion();
        sol.setCodigo(JOptionPane.showInputDialog("Digite el código de la solicitud:"));
        sol.setUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario:"));
        sol.setMotivo(JOptionPane.showInputDialog("Digite el motivo de la solicitud:"));
        sol.setEstado("Pendiente");

        if (sol.getCodigo() == null || sol.getUsuario() == null || sol.getMotivo() == null) {
            JOptionPane.showMessageDialog(null, "¡Solicitud cancelada!");
            return;
        }
        if (sol.getCodigo().equals("") || sol.getUsuario().equals("") || sol.getMotivo().equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        int dia;
        int mes;
        int anio;
        try {
            dia = Integer.parseInt(JOptionPane.showInputDialog("Digite el día:"));
            mes = Integer.parseInt(JOptionPane.showInputDialog("Digite el mes:"));
            anio = Integer.parseInt(JOptionPane.showInputDialog("Digite el año:"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "¡Debe digitar un número válido en la fecha!");
            return;
        }
        if (anio < 2000 || mes < 1 || mes > 12 || dia < 1 || dia > 31
                || (mes == 2 && dia > 29)
                || ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30)) {
            JOptionPane.showMessageDialog(null, "¡La fecha no es válida!");
            return;
        }
        sol.setFecha(dia + "/" + mes + "/" + anio);

        NodoCAtencion aux = inicio;
        while (aux != null) {
            if (aux.getElemento().getCodigo().equalsIgnoreCase(sol.getCodigo())) {
                JOptionPane.showMessageDialog(null, "¡Ya existe una solicitud con ese código!");
                return;
            }
            aux = aux.getSiguiente();
        }

        NodoCAtencion nuevo = new NodoCAtencion();
        nuevo.setElemento(sol);
        if (esVacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        JOptionPane.showMessageDialog(null, "¡Solicitud encolada correctamente!");
    }

    public void desencolar() {
        if (!esVacia()) {
            SolicitudAtencion sol = inicio.getElemento();
            inicio = inicio.getSiguiente();
            if (inicio == null) {
                fin = null;
            }
            sol.setEstado("Atendida");
            JOptionPane.showMessageDialog(null, "Se atendió la solicitud " + sol.getCodigo()
                    + " de " + sol.getUsuario());
        } else {
            JOptionPane.showMessageDialog(null, "¡No hay solicitudes para atender, cola vacía!");
        }
    }

    public void consultar() {
        if (!esVacia()) {
            JOptionPane.showMessageDialog(null, "Siguiente en ser atendido:\n"
                    + "Código: " + inicio.getElemento().getCodigo()
                    + "\nUsuario: " + inicio.getElemento().getUsuario()
                    + "\nMotivo: " + inicio.getElemento().getMotivo()
                    + "\nFecha: " + inicio.getElemento().getFecha()
                    + "\nEstado: " + inicio.getElemento().getEstado());
        } else {
            JOptionPane.showMessageDialog(null, "¡No hay solicitudes, cola vacía!");
        }
    }

    public void mostrarCola() {
        if (!esVacia()) {
            String s = "";
            NodoCAtencion aux = inicio;
            while (aux != null) {
                s = s + "Código: " + aux.getElemento().getCodigo()
                        + "\nUsuario: " + aux.getElemento().getUsuario()
                        + "\nMotivo: " + aux.getElemento().getMotivo()
                        + "\nFecha: " + aux.getElemento().getFecha()
                        + "\nEstado: " + aux.getElemento().getEstado()
                        + "\n----------------------\n";
                aux = aux.getSiguiente();
            }
            JOptionPane.showMessageDialog(null, "La cola contiene: \n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, cola vacía!");
        }
    }
}
