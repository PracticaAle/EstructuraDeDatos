package View;

import Datos.Reservacion;
import Rutinas.RutinaABB;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;

public class frameHistorial extends javax.swing.JFrame {

    private RutinaABB historial = new RutinaABB();
    private PanelArbol panelArbol;
    private JTextArea txtResultado;
    private JComboBox<String> cmbOrden;
    private JLabel lblInfo;

    public frameHistorial() {
        initComponents();
    }

    private JButton crearBoton(String texto, Color fondo, Color letra) {
        JButton boton = new JButton(texto);
        boton.setBackground(fondo);
        boton.setForeground(letra);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setFocusPainted(false);
        return boton;
    }

    private void initComponents() {
        setTitle("Historial de reservaciones");
        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);

        JLabel lblTitulo = new JLabel("Historial de Reservaciones - Árbol Binario de Búsqueda");
        lblTitulo.setBackground(new Color(30, 41, 59));
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setOpaque(true);
        lblTitulo.setPreferredSize(new Dimension(100, 70));

        Color azul = new Color(37, 99, 235);
        Color verde = new Color(22, 163, 74);
        Color gris = new Color(71, 85, 105);
        Color claro = new Color(226, 232, 240);

        JButton btnRegistrar = crearBoton("Registrar reservación", azul, Color.WHITE);
        JButton btnBuscarCodigo = crearBoton("Buscar por código", gris, Color.WHITE);
        JButton btnBuscarFecha = crearBoton("Buscar por fecha", gris, Color.WHITE);
        JButton btnInorden = crearBoton("Recorrido Inorden", verde, Color.WHITE);
        JButton btnPreorden = crearBoton("Recorrido Preorden", verde, Color.WHITE);
        JButton btnPostorden = crearBoton("Recorrido Postorden", verde, Color.WHITE);
        JButton btnArbolTexto = crearBoton("Árbol en texto", verde, Color.WHITE);
        JButton btnEstadisticas = crearBoton("Estadísticas de espacios", azul, Color.WHITE);
        JButton btnRegresar = crearBoton("Regresar", claro, new Color(30, 41, 59));

        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);
        btnBuscarCodigo.addActionListener(this::btnBuscarCodigoActionPerformed);
        btnBuscarFecha.addActionListener(this::btnBuscarFechaActionPerformed);
        btnInorden.addActionListener(this::btnInordenActionPerformed);
        btnPreorden.addActionListener(this::btnPreordenActionPerformed);
        btnPostorden.addActionListener(this::btnPostordenActionPerformed);
        btnArbolTexto.addActionListener(this::btnArbolTextoActionPerformed);
        btnEstadisticas.addActionListener(this::btnEstadisticasActionPerformed);
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        JPanel panelBotones = new JPanel(new GridLayout(9, 1, 0, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 8));
        panelBotones.setPreferredSize(new Dimension(250, 100));
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnBuscarCodigo);
        panelBotones.add(btnBuscarFecha);
        panelBotones.add(btnInorden);
        panelBotones.add(btnPreorden);
        panelBotones.add(btnPostorden);
        panelBotones.add(btnArbolTexto);
        panelBotones.add(btnEstadisticas);
        panelBotones.add(btnRegresar);

        cmbOrden = new JComboBox<>(new String[]{"Código de reservación", "Fecha"});
        cmbOrden.addActionListener(this::cmbOrdenActionPerformed);
        lblInfo = new JLabel(" ");
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblInfo.setForeground(new Color(100, 116, 139));
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JLabel lblOrden = new JLabel("Árbol ordenado por:");
        lblOrden.setFont(new Font("Segoe UI", Font.BOLD, 13));
        barra.add(lblOrden);
        barra.add(cmbOrden);
        barra.add(lblInfo);

        panelArbol = new PanelArbol(historial);
        JScrollPane scrollArbol = new JScrollPane(panelArbol);
        scrollArbol.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtResultado.setMargin(new java.awt.Insets(8, 10, 8, 10));
        JScrollPane scrollTexto = new JScrollPane(txtResultado);
        scrollTexto.setBorder(BorderFactory.createTitledBorder("Resultado"));

        JSplitPane division = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollArbol, scrollTexto);
        division.setResizeWeight(0.62);
        division.setBorder(null);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBorder(BorderFactory.createEmptyBorder(0, 8, 12, 16));
        centro.add(barra, BorderLayout.NORTH);
        centro.add(division, BorderLayout.CENTER);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(lblTitulo, BorderLayout.NORTH);
        getContentPane().add(panelBotones, BorderLayout.WEST);
        getContentPane().add(centro, BorderLayout.CENTER);

        setSize(1240, 760);
        setLocationRelativeTo(null);
        refrescar();
    }

    private boolean porFecha() {
        return cmbOrden.getSelectedIndex() == 1;
    }

    private String nombreOrden() {
        if (porFecha()) {
            return "fecha";
        } else {
            return "código";
        }
    }

    private void refrescar() {
        panelArbol.setPorFecha(porFecha());
        lblInfo.setText("Reservaciones: " + historial.contarReservaciones() + "   |   Altura del árbol: " + historial.altura());
    }

    private boolean hayDatos() {
        if (historial.esVacio()) {
            txtResultado.setText("El historial está vacío. Registre una reservación primero.");
            panelArbol.quitarResaltado();
            return false;
        }
        return true;
    }

    private void mostrarResultado(String titulo, String cuerpo) {
        txtResultado.setText(titulo + "\n\n" + cuerpo);
        txtResultado.setCaretPosition(0);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        historial.registrarReservacion();
        panelArbol.quitarResaltado();
        refrescar();
    }

    private void btnBuscarCodigoActionPerformed(java.awt.event.ActionEvent evt) {
        if (!hayDatos()) {
            return;
        }
        String codigo = JOptionPane.showInputDialog("Digite el código de la reservación:");
        if (codigo == null) {
            return;
        }
        Reservacion r = historial.buscarPorCodigo(codigo);
        if (r == null) {
            panelArbol.quitarResaltado();
            mostrarResultado("Búsqueda por código: " + codigo.trim(),
                    "No existe esa reservación en el historial.\nSe hicieron " + historial.getComparaciones()
                    + " comparaciones de " + historial.contarReservaciones() + " reservaciones.");
        } else {
            panelArbol.resaltarCodigo(r.getIdReservacion());
            mostrarResultado("Búsqueda por código: " + r.getIdReservacion(),
                    historial.detalle(r) + "\n\nSe hicieron " + historial.getComparaciones()
                    + " comparaciones de " + historial.contarReservaciones() + " reservaciones.");
        }
    }

    private void btnBuscarFechaActionPerformed(java.awt.event.ActionEvent evt) {
        if (!hayDatos()) {
            return;
        }
        String fecha = JOptionPane.showInputDialog("Digite la fecha (dd/mm/aaaa):");
        if (fecha == null) {
            return;
        }
        String resultado = historial.buscarPorFecha(fecha);
        if (resultado == null) {
            panelArbol.quitarResaltado();
            JOptionPane.showMessageDialog(null, historial.getMensajeError());
        } else if (resultado.equals("")) {
            panelArbol.quitarResaltado();
            mostrarResultado("Búsqueda por fecha: " + fecha.trim(),
                    "No hay reservaciones en esa fecha.\nSe hicieron " + historial.getComparaciones()
                    + " comparaciones de " + historial.contarReservaciones() + " reservaciones.");
        } else {
            panelArbol.resaltarFecha(historial.claveFecha(fecha));
            mostrarResultado("Búsqueda por fecha: " + fecha.trim() + "  (" + historial.getEncontradas() + " encontradas)",
                    resultado + "\nSe hicieron " + historial.getComparaciones()
                    + " comparaciones de " + historial.contarReservaciones() + " reservaciones.");
        }
    }

    private void btnInordenActionPerformed(java.awt.event.ActionEvent evt) {
        if (hayDatos()) {
            panelArbol.quitarResaltado();
            mostrarResultado("Recorrido INORDEN (izquierdo, raíz, derecho) - árbol por " + nombreOrden(),
                    historial.inOrden(porFecha()));
        }
    }

    private void btnPreordenActionPerformed(java.awt.event.ActionEvent evt) {
        if (hayDatos()) {
            panelArbol.quitarResaltado();
            mostrarResultado("Recorrido PREORDEN (raíz, izquierdo, derecho) - árbol por " + nombreOrden(),
                    historial.preOrden(porFecha()));
        }
    }

    private void btnPostordenActionPerformed(java.awt.event.ActionEvent evt) {
        if (hayDatos()) {
            panelArbol.quitarResaltado();
            mostrarResultado("Recorrido POSTORDEN (izquierdo, derecho, raíz) - árbol por " + nombreOrden(),
                    historial.postOrden(porFecha()));
        }
    }

    private void btnArbolTextoActionPerformed(java.awt.event.ActionEvent evt) {
        if (hayDatos()) {
            panelArbol.quitarResaltado();
            mostrarResultado("Estructura del árbol por " + nombreOrden(), historial.mostrarArbol(porFecha()));
        }
    }

    private void btnEstadisticasActionPerformed(java.awt.event.ActionEvent evt) {
        if (hayDatos()) {
            panelArbol.quitarResaltado();
            mostrarResultado("Estadísticas de utilización de los espacios", historial.estadisticas());
        }
    }

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void cmbOrdenActionPerformed(java.awt.event.ActionEvent evt) {
        panelArbol.quitarResaltado();
        refrescar();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            frameHistorial ventana = new frameHistorial();
            ventana.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            ventana.setVisible(true);
        });
    }
}
