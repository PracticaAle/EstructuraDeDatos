package Rutinas;

import Datos.SolicitudVIP;
import Estrcuturas.NodoPVIP;
import javax.swing.JOptionPane;

public class RutinaPilaVIP {

    private NodoPVIP base;

    public RutinaPilaVIP() {
        this.base = null;
    }

    public boolean esVacia() {
        if (base == null) {
            return true;
        } else {
            return false;
        }
    }

    public void apilar() {
        SolicitudVIP sol = new SolicitudVIP();
        sol.setCodigo(JOptionPane.showInputDialog("Digite el código de la solicitud VIP:"));
        sol.setUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario:"));
        sol.setPrioridad(JOptionPane.showInputDialog("Digite la prioridad (Alta, Media o Baja):"));
        sol.setEstado("Pendiente");

        if (sol.getCodigo() == null || sol.getUsuario() == null || sol.getPrioridad() == null) {
            JOptionPane.showMessageDialog(null, "¡Solicitud cancelada!");
            return;
        }
        if (sol.getCodigo().equals("") || sol.getUsuario().equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        if (!sol.getPrioridad().equalsIgnoreCase("Alta") && !sol.getPrioridad().equalsIgnoreCase("Media")
                && !sol.getPrioridad().equalsIgnoreCase("Baja")) {
            JOptionPane.showMessageDialog(null, "¡La prioridad debe ser Alta, Media o Baja!");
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

        if (consultarRecursivo(base, sol.getCodigo()) != null) {
            JOptionPane.showMessageDialog(null, "¡Ya existe una solicitud con ese código!");
            return;
        }

        base = apilarRecursivo(base, sol);
        JOptionPane.showMessageDialog(null, "¡Solicitud apilada correctamente!");
    }

    public NodoPVIP apilarRecursivo(NodoPVIP actual, SolicitudVIP solicitud) {
        if (actual == null) {
            NodoPVIP nuevo = new NodoPVIP();
            nuevo.setElemento(solicitud);
            return nuevo;
        } else {
            actual.setSiguiente(apilarRecursivo(actual.getSiguiente(), solicitud));
            return actual;
        }
    }

    public void consultar() {
        if (!esVacia()) {
            SolicitudVIP sol = consultarRecursivo(base, JOptionPane.showInputDialog("Digite el código de la solicitud que desea consultar:"));
            if (sol != null) {
                JOptionPane.showMessageDialog(null, "Solicitud encontrada:\n"
                        + "Código: " + sol.getCodigo()
                        + "\nUsuario: " + sol.getUsuario()
                        + "\nFecha: " + sol.getFecha()
                        + "\nPrioridad: " + sol.getPrioridad()
                        + "\nEstado: " + sol.getEstado());
            } else {
                JOptionPane.showMessageDialog(null, "¡No existe una solicitud con ese código!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡No hay solicitudes, pila vacía!");
        }
    }

    private SolicitudVIP consultarRecursivo(NodoPVIP actual, String codigo) {
        if (actual == null) {
            return null;
        }
        if (actual.getElemento().getCodigo().equalsIgnoreCase(codigo)) {
            return actual.getElemento();
        }
        return consultarRecursivo(actual.getSiguiente(), codigo);
    }

    public void procesar() {
        if (!esVacia()) {
            SolicitudVIP sol = ultimoRecursivo(base);
            base = procesarRecursivo(base);
            sol.setEstado("Procesada");
            JOptionPane.showMessageDialog(null, "Se procesó la solicitud " + sol.getCodigo()
                    + " de " + sol.getUsuario());
        } else {
            JOptionPane.showMessageDialog(null, "¡No hay solicitudes para procesar, pila vacía!");
        }
    }

    private SolicitudVIP ultimoRecursivo(NodoPVIP actual) {
        if (actual.getSiguiente() == null) {
            return actual.getElemento();
        } else {
            return ultimoRecursivo(actual.getSiguiente());
        }
    }

    private NodoPVIP procesarRecursivo(NodoPVIP actual) {
        if (actual.getSiguiente() == null) {
            return null;
        } else {
            actual.setSiguiente(procesarRecursivo(actual.getSiguiente()));
            return actual;
        }
    }

    public void mostrarPila() {
        if (!esVacia()) {
            JOptionPane.showMessageDialog(null, "La pila contiene: \n" + mostrarRecursivo(base));
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, pila vacía!");
        }
    }

    private String mostrarRecursivo(NodoPVIP actual) {
        if (actual == null) {
            return "";
        } else {
            String s = mostrarRecursivo(actual.getSiguiente());
            return s + "Código: " + actual.getElemento().getCodigo()
                    + "\nUsuario: " + actual.getElemento().getUsuario()
                    + "\nFecha: " + actual.getElemento().getFecha()
                    + "\nPrioridad: " + actual.getElemento().getPrioridad()
                    + "\nEstado: " + actual.getElemento().getEstado()
                    + "\n----------------------\n";
        }
    }
}
