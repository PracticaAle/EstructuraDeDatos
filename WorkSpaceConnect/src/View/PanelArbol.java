package View;

import Estrcuturas.NodoABB;
import Rutinas.RutinaABB;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class PanelArbol extends JPanel {

    private static final int ANCHO_NODO = 92;
    private static final int ALTO_NODO = 46;
    private static final int SEPARACION = 104;
    private static final int ALTO_NIVEL = 86;
    private static final int MARGEN = 40;

    private RutinaABB rutina;
    private boolean porFecha;
    private String codigoResaltado;
    private int claveResaltada;

    public PanelArbol(RutinaABB rutina) {
        this.rutina = rutina;
        this.porFecha = false;
        this.codigoResaltado = null;
        this.claveResaltada = -1;
        setBackground(Color.WHITE);
        actualizar();
    }

    public void setPorFecha(boolean porFecha) {
        this.porFecha = porFecha;
        actualizar();
    }

    public void resaltarCodigo(String codigo) {
        this.codigoResaltado = codigo;
        this.claveResaltada = -1;
        repaint();
    }

    public void resaltarFecha(int clave) {
        this.claveResaltada = clave;
        this.codigoResaltado = null;
        repaint();
    }

    public void quitarResaltado() {
        this.codigoResaltado = null;
        this.claveResaltada = -1;
        repaint();
    }

    public void actualizar() {
        NodoABB raiz = rutina.getRaiz(porFecha);
        if (raiz == null) {
            setPreferredSize(new Dimension(400, 200));
        } else {
            int cantidad = rutina.contarNodos(raiz);
            int altura = rutina.altura();
            setPreferredSize(new Dimension(MARGEN * 2 + cantidad * SEPARACION, MARGEN * 2 + altura * ALTO_NIVEL));
        }
        revalidate();
        repaint();
    }

    private boolean estaResaltado(NodoABB nodo) {
        if (codigoResaltado != null && nodo.getElemento().getIdReservacion().equals(codigoResaltado)) {
            return true;
        }
        if (claveResaltada != -1 && rutina.claveFecha(nodo.getElemento().getFecha()) == claveResaltada) {
            return true;
        }
        return false;
    }

    private String ajustar(String texto, FontMetrics fm, int ancho) {
        while (texto.length() > 1 && fm.stringWidth(texto) > ancho) {
            texto = texto.substring(0, texto.length() - 1);
        }
        return texto;
    }

    private void dibujar(Graphics2D g, NodoABB nodo, int nivel, int antes, int px, int py, boolean lineas) {
        if (nodo == null) {
            return;
        }
        int indice = antes + rutina.contarNodos(nodo.getEnlaceIzq());
        int cx = MARGEN + indice * SEPARACION + SEPARACION / 2;
        int cy = MARGEN + nivel * ALTO_NIVEL + ALTO_NODO / 2;
        if (lineas) {
            if (px >= 0) {
                g.setColor(new Color(71, 85, 105));
                g.setStroke(new BasicStroke(2f));
                g.drawLine(px, py + ALTO_NODO / 2, cx, cy - ALTO_NODO / 2);
            }
        } else {
            boolean resaltado = estaResaltado(nodo);
            int x = cx - ANCHO_NODO / 2;
            int y = cy - ALTO_NODO / 2;
            if (resaltado) {
                g.setColor(new Color(253, 224, 71));
            } else {
                g.setColor(new Color(219, 234, 254));
            }
            g.fillRoundRect(x, y, ANCHO_NODO, ALTO_NODO, 14, 14);
            if (resaltado) {
                g.setColor(new Color(217, 119, 6));
            } else {
                g.setColor(new Color(37, 99, 235));
            }
            if (nivel == 0) {
                g.setStroke(new BasicStroke(3.5f));
            } else {
                g.setStroke(new BasicStroke(2f));
            }
            g.drawRoundRect(x, y, ANCHO_NODO, ALTO_NODO, 14, 14);
            g.setColor(new Color(30, 41, 59));
            Font negrita = new Font("Segoe UI", Font.BOLD, 13);
            g.setFont(negrita);
            FontMetrics fm = g.getFontMetrics();
            String codigo = ajustar(nodo.getElemento().getIdReservacion(), fm, ANCHO_NODO - 10);
            g.drawString(codigo, cx - fm.stringWidth(codigo) / 2, y + 19);
            Font normal = new Font("Segoe UI", Font.PLAIN, 11);
            g.setFont(normal);
            fm = g.getFontMetrics();
            String fecha = ajustar(nodo.getElemento().getFecha(), fm, ANCHO_NODO - 10);
            g.drawString(fecha, cx - fm.stringWidth(fecha) / 2, y + 36);
            if (nivel == 0) {
                g.setColor(new Color(217, 119, 6));
                g.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g.drawString("raíz", x, y - 5);
            }
        }
        dibujar(g, nodo.getEnlaceIzq(), nivel + 1, antes, cx, cy, lineas);
        dibujar(g, nodo.getEnlaceDer(), nivel + 1, indice + 1, cx, cy, lineas);
    }

    @Override
    protected void paintComponent(Graphics graficos) {
        super.paintComponent(graficos);
        Graphics2D g = (Graphics2D) graficos;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        NodoABB raiz = rutina.getRaiz(porFecha);
        if (raiz == null) {
            g.setColor(new Color(100, 116, 139));
            g.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            g.drawString("El historial está vacío. Registre una reservación para ver el árbol.", 30, 50);
        } else {
            dibujar(g, raiz, 0, 0, -1, -1, true);
            dibujar(g, raiz, 0, 0, -1, -1, false);
        }
    }
}
