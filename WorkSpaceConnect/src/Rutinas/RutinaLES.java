package Rutinas;

import Datos.Usuario;
import Estrcuturas.NodoLES;
import javax.swing.JOptionPane;

public class RutinaLES {

    private NodoLES inicio;

    public RutinaLES() {
        this.inicio = null;
    }

    public boolean esVacia() {
        if (inicio == null) {
            return true;
        } else {
            return false;
        }
    }

    public void registrarUsuario() {
        Usuario u = new Usuario();
        u.setIdentificacion(JOptionPane.showInputDialog("Digite la identificación:"));
        u.setNombreCompleto(JOptionPane.showInputDialog("Digite el nombre completo:"));
        u.setCorreoElectronico(JOptionPane.showInputDialog("Digite el correo electrónico:"));
        u.setTelefono(JOptionPane.showInputDialog("Digite el teléfono (8 dígitos):"));
        u.setTipoUsuario(JOptionPane.showInputDialog("Digite el tipo de usuario:"));
        u.setEstado("Activo");

        if (u.getIdentificacion() == null || u.getNombreCompleto() == null || u.getCorreoElectronico() == null
                || u.getTelefono() == null || u.getTipoUsuario() == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        if (u.getIdentificacion().equals("") || u.getNombreCompleto().equals("")
                || u.getCorreoElectronico().equals("") || u.getTelefono().equals("")
                || u.getTipoUsuario().equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        if (!u.getCorreoElectronico().contains("@") || !u.getCorreoElectronico().contains(".")
                || u.getCorreoElectronico().contains(" ")) {
            JOptionPane.showMessageDialog(null, "¡El correo electrónico no es válido!");
            return;
        }
        int telefono;
        try {
            telefono = Integer.parseInt(u.getTelefono());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "¡El teléfono debe ser un número!");
            return;
        }
        if (telefono < 10000000 || telefono > 99999999) {
            JOptionPane.showMessageDialog(null, "¡El teléfono debe tener 8 dígitos!");
            return;
        }
        if (buscarUsuario(u.getIdentificacion()) != null) {
            JOptionPane.showMessageDialog(null, "¡Ya existe un usuario con esa identificación!");
            return;
        }

        NodoLES nuevo = new NodoLES();
        nuevo.setElemento(u);
        if (esVacia()) {
            inicio = nuevo;
        } else {
            NodoLES aux = inicio;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
        JOptionPane.showMessageDialog(null, "¡Usuario registrado correctamente!");
    }

    public Usuario buscarUsuario(String identificacion) {
        NodoLES aux = inicio;
        while (aux != null) {
            if (aux.getElemento().getIdentificacion().equals(identificacion)) {
                return aux.getElemento();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public void modificarUsuario() {
        Usuario u = buscarUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario a modificar:"));
        if (u != null) {
            String nombre = u.getNombreCompleto();
            String correo = u.getCorreoElectronico();
            String telefono = u.getTelefono();
            String tipo = u.getTipoUsuario();
            boolean correcto = true;

            u.setNombreCompleto(JOptionPane.showInputDialog("Digite el nuevo nombre completo:"));
            u.setCorreoElectronico(JOptionPane.showInputDialog("Digite el nuevo correo electrónico:"));
            u.setTelefono(JOptionPane.showInputDialog("Digite el nuevo teléfono (8 dígitos):"));
            u.setTipoUsuario(JOptionPane.showInputDialog("Digite el nuevo tipo de usuario:"));

            if (u.getNombreCompleto() == null || u.getCorreoElectronico() == null
                    || u.getTelefono() == null || u.getTipoUsuario() == null) {
                JOptionPane.showMessageDialog(null, "¡Modificación cancelada!");
                correcto = false;
            } else if (u.getNombreCompleto().equals("") || u.getCorreoElectronico().equals("")
                    || u.getTelefono().equals("") || u.getTipoUsuario().equals("")) {
                JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
                correcto = false;
            } else if (!u.getCorreoElectronico().contains("@") || !u.getCorreoElectronico().contains(".")
                    || u.getCorreoElectronico().contains(" ")) {
                JOptionPane.showMessageDialog(null, "¡El correo electrónico no es válido!");
                correcto = false;
            } else {
                try {
                    int numero = Integer.parseInt(u.getTelefono());
                    if (numero < 10000000 || numero > 99999999) {
                        JOptionPane.showMessageDialog(null, "¡El teléfono debe tener 8 dígitos!");
                        correcto = false;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "¡El teléfono debe ser un número!");
                    correcto = false;
                }
            }

            if (correcto) {
                JOptionPane.showMessageDialog(null, "¡Usuario modificado correctamente!");
            } else {
                u.setNombreCompleto(nombre);
                u.setCorreoElectronico(correo);
                u.setTelefono(telefono);
                u.setTipoUsuario(tipo);
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Usuario no encontrado!");
        }
    }

    public void consultarUsuario() {
        Usuario u = buscarUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario a buscar:"));
        if (u != null) {
            JOptionPane.showMessageDialog(null, "Identificacion: " + u.getIdentificacion()
                    + "\nNombre: " + u.getNombreCompleto()
                    + "\nCorreo: " + u.getCorreoElectronico()
                    + "\nTelefono: " + u.getTelefono()
                    + "\nTipo de usuario: " + u.getTipoUsuario()
                    + "\nEstado: " + u.getEstado());
        } else {
            JOptionPane.showMessageDialog(null, "¡Usuario no encontrado!");
        }
    }

    public void mostrarUsuarios() {
        if (!esVacia()) {
            String s = "";
            NodoLES aux = inicio;
            while (aux != null) {
                s = s + "Identificacion: " + aux.getElemento().getIdentificacion()
                        + "\nNombre: " + aux.getElemento().getNombreCompleto()
                        + "\nCorreo: " + aux.getElemento().getCorreoElectronico()
                        + "\nTelefono: " + aux.getElemento().getTelefono()
                        + "\nTipo de usuario: " + aux.getElemento().getTipoUsuario()
                        + "\nEstado: " + aux.getElemento().getEstado()
                        + "\n-------------------------\n";
                aux = aux.getSiguiente();
            }
            JOptionPane.showMessageDialog(null, "Los usuarios registrados son: \n" + s);
        } else {
            JOptionPane.showMessageDialog(null, "¡No se puede mostrar, lista vacía!");
        }
    }

    public void validarAcceso() {
        Usuario u = buscarUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario:"));
        if (u == null) {
            JOptionPane.showMessageDialog(null, "¡Acceso denegado: el usuario no existe!");
        } else if (u.getEstado().equals("Activo")) {
            JOptionPane.showMessageDialog(null, "¡Acceso permitido!");
        } else {
            JOptionPane.showMessageDialog(null, "¡Acceso denegado: el usuario está inactivo!");
        }
    }

    public void inactivarUsuario(RutinaLDC reservaciones) {
        Usuario u = buscarUsuario(JOptionPane.showInputDialog("Digite la identificación del usuario a inactivar:"));
        if (u != null) {
            if (!reservaciones.tieneReservacionesUsuario(u.getIdentificacion())) {
                u.setEstado("Inactivo");
                JOptionPane.showMessageDialog(null, "¡Usuario inactivado!");
            } else {
                JOptionPane.showMessageDialog(null, "¡No se puede inactivar: el usuario tiene reservaciones!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Usuario no encontrado!");
        }
    }
}
