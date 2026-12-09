package Rutinas;

import Datos.Espacio;
import Estrcuturas.NodoLSC;
import javax.swing.JOptionPane;

public class RutinaLSC {

    private NodoLSC inicio;
    private NodoLSC fin;

    public RutinaLSC() {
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

    public void registrarEspacio() {
        Espacio e = new Espacio();
        e.setCodigo(JOptionPane.showInputDialog("Digite el código del espacio:"));
        e.setNombre(JOptionPane.showInputDialog("Digite el nombre del espacio:"));
        try {
            e.setCapacidad(Integer.parseInt(JOptionPane.showInputDialog("Digite la capacidad:")));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "¡La capacidad debe ser un número entero!");
            return;
        }
        e.setUbicacion(JOptionPane.showInputDialog("Digite la ubicación:"));
        e.setEstado("Activo");

        if (e.getCodigo() == null || e.getNombre() == null || e.getUbicacion() == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        if (e.getCodigo().equals("") || e.getNombre().equals("") || e.getUbicacion().equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        if (e.getCapacidad() <= 0) {
            JOptionPane.showMessageDialog(null, "¡La capacidad debe ser mayor que cero!");
            return;
        }
        if (buscarEspacio(e.getCodigo()) != null) {
            JOptionPane.showMessageDialog(null, "¡Ya existe un espacio con ese código!");
            return;
        }

        NodoLSC nuevo = new NodoLSC();
        nuevo.setElemento(e);
        if (esVacia()) {
            inicio = nuevo;
            fin = nuevo;
            fin.setSiguiente(inicio);
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
            fin.setSiguiente(inicio);
        }
        JOptionPane.showMessageDialog(null, "¡Espacio registrado correctamente!");
    }

    public Espacio buscarEspacio(String codigo) {
        if (!esVacia()) {
            NodoLSC aux = inicio;
            do {
                if (aux.getElemento().getCodigo().equals(codigo)) {
                    return aux.getElemento();
                }
                aux = aux.getSiguiente();
            } while (aux != inicio);
        }
        return null;
    }

    public void modificarEspacio() {
        Espacio e = buscarEspacio(JOptionPane.showInputDialog("Digite el código del espacio a modificar:"));
        if (e != null) {
            String nombre = e.getNombre();
            int capacidad = e.getCapacidad();
            String ubicacion = e.getUbicacion();
            boolean correcto = true;

            e.setNombre(JOptionPane.showInputDialog("Digite el nuevo nombre:"));
            try {
                e.setCapacidad(Integer.parseInt(JOptionPane.showInputDialog("Digite la nueva capacidad:")));
                e.setUbicacion(JOptionPane.showInputDialog("Digite la nueva ubicación:"));

                if (e.getNombre() == null || e.getUbicacion() == null) {
                    JOptionPane.showMessageDialog(null, "¡Modificación cancelada!");
                    correcto = false;
                } else if (e.getNombre().equals("") || e.getUbicacion().equals("")) {
                    JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
                    correcto = false;
                } else if (e.getCapacidad() <= 0) {
                    JOptionPane.showMessageDialog(null, "¡La capacidad debe ser mayor que cero!");
                    correcto = false;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "¡La capacidad debe ser un número entero!");
                correcto = false;
            }

            if (correcto) {
                JOptionPane.showMessageDialog(null, "¡Espacio modificado correctamente!");
            } else {
                e.setNombre(nombre);
                e.setCapacidad(capacidad);
                e.setUbicacion(ubicacion);
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Espacio no encontrado!");
        }
    }

    public void consultarEspacio() {
        Espacio e = buscarEspacio(JOptionPane.showInputDialog("Digite el código del espacio a buscar:"));
        if (e != null) {
            JOptionPane.showMessageDialog(null, "Codigo: " + e.getCodigo()
                    + "\nNombre: " + e.getNombre()
                    + "\nCapacidad: " + e.getCapacidad()
                    + "\nUbicacion: " + e.getUbicacion()
                    + "\nEstado: " + e.getEstado());
        } else {
            JOptionPane.showMessageDialog(null, "¡Espacio no encontrado!");
        }
    }

    public void mostrarEspacios() {
        if (!esVacia()) {
            String s = "";
            NodoLSC aux = inicio;
            do {
                s = s + "Codigo: " + aux.getElemento().getCodigo()
                        + "\nNombre: " + aux.getElemento().getNombre()
                        + "\nCapacidad: " + aux.getElemento().getCapacidad()
                        + "\nUbicacion: " + aux.getElemento().getUbicacion()
                        + "\nEstado: " + aux.getElemento().getEstado()
                        + "\n-------------------------\n";
                aux = aux.getSiguiente();
            } while (aux != inicio);
            JOptionPane.showMessageDialog(null, "Los espacios registrados son: \n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, lista vacía!");
        }
    }

    public void inactivarEspacio(RutinaLDC reservaciones) {
        Espacio e = buscarEspacio(JOptionPane.showInputDialog("Digite el código del espacio a inactivar:"));
        if (e != null) {
            if (!reservaciones.tieneReservacionesEspacio(e.getCodigo())) {
                e.setEstado("Inactivo");
                JOptionPane.showMessageDialog(null, "¡Espacio inactivado!");
            } else {
                JOptionPane.showMessageDialog(null, "¡No se puede inactivar: el espacio tiene reservaciones!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Espacio no encontrado!");
        }
    }
}
