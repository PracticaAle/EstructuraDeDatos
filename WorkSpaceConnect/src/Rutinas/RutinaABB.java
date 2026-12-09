package Rutinas;

import Datos.Reservacion;
import Estrcuturas.NodoABB;
import javax.swing.JOptionPane;

public class RutinaABB {

    private NodoABB raizCodigo;
    private NodoABB raizFecha;
    private String mensajeError;
    private int comparaciones;
    private int encontradas;
    private int contador;
    private String[] espacios;
    private int[] cantidadEspacio;
    private int[] horasEspacio;
    private double[] ingresosEspacio;
    private int usados;

    public RutinaABB() {
        this.raizCodigo = null;
        this.raizFecha = null;
        this.mensajeError = "";
        this.comparaciones = 0;
        this.encontradas = 0;
        this.contador = 0;
        this.usados = 0;
    }

    public boolean esVacio() {
        if (raizCodigo == null) {
            return true;
        } else {
            return false;
        }
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public int getEncontradas() {
        return encontradas;
    }

    public NodoABB getRaiz(boolean porFecha) {
        if (porFecha) {
            return raizFecha;
        } else {
            return raizCodigo;
        }
    }

    private String texto(String t) {
        if (t == null) {
            return "";
        } else {
            return t.trim();
        }
    }

    private boolean anioBisiesto(int anio) {
        if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) {
            return true;
        } else {
            return false;
        }
    }

    private int diasDelMes(int mes, int anio) {
        if (mes == 2) {
            if (anioBisiesto(anio)) {
                return 29;
            } else {
                return 28;
            }
        }
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }
        return 31;
    }

    public int claveFecha(String fecha) {
        if (fecha == null) {
            return -1;
        }
        fecha = fecha.trim();
        int p1 = fecha.indexOf('/');
        int p2 = fecha.lastIndexOf('/');
        if (p1 <= 0 || p2 <= p1 + 1 || p2 == fecha.length() - 1) {
            return -1;
        }
        int dia;
        int mes;
        int anio;
        try {
            dia = Integer.parseInt(fecha.substring(0, p1));
            mes = Integer.parseInt(fecha.substring(p1 + 1, p2));
            anio = Integer.parseInt(fecha.substring(p2 + 1));
        } catch (NumberFormatException e) {
            return -1;
        }
        if (anio < 1900 || anio > 2200 || mes < 1 || mes > 12) {
            return -1;
        }
        if (dia < 1 || dia > diasDelMes(mes, anio)) {
            return -1;
        }
        return anio * 10000 + mes * 100 + dia;
    }

    private Reservacion copiar(Reservacion r) {
        Reservacion c = new Reservacion();
        c.setIdReservacion(texto(r.getIdReservacion()));
        c.setIdUsuario(texto(r.getIdUsuario()));
        c.setCodigoEspacio(texto(r.getCodigoEspacio()));
        c.setFecha(texto(r.getFecha()));
        c.setHoraInicio(texto(r.getHoraInicio()));
        c.setHoraFin(texto(r.getHoraFin()));
        c.setHorasReservadas(r.getHorasReservadas());
        c.setCostoTotal(r.getCostoTotal());
        return c;
    }

    private int comparar(Reservacion a, Reservacion b) {
        int ka = claveFecha(a.getFecha());
        int kb = claveFecha(b.getFecha());
        if (ka < kb) {
            return -1;
        } else if (ka > kb) {
            return 1;
        } else {
            return a.getIdReservacion().compareTo(b.getIdReservacion());
        }
    }

    public boolean insertar(Reservacion r) {
        mensajeError = "";
        if (r == null) {
            mensajeError = "La reservación no existe.";
            return false;
        }
        if (texto(r.getIdReservacion()).equals("")) {
            mensajeError = "El código de la reservación es obligatorio.";
            return false;
        }
        if (claveFecha(r.getFecha()) == -1) {
            mensajeError = "La fecha no es válida (use dd/mm/aaaa).";
            return false;
        }
        Reservacion copia = copiar(r);
        if (buscarNodoCodigo(raizCodigo, copia.getIdReservacion()) != null) {
            mensajeError = "Ya existe una reservación con el código " + copia.getIdReservacion() + ".";
            return false;
        }
        NodoABB nuevoCodigo = new NodoABB();
        nuevoCodigo.setElemento(copia);
        NodoABB nuevoFecha = new NodoABB();
        nuevoFecha.setElemento(copia);
        if (esVacio()) {
            raizCodigo = nuevoCodigo;
            raizFecha = nuevoFecha;
        } else {
            insertarPorCodigo(raizCodigo, nuevoCodigo);
            insertarPorFecha(raizFecha, nuevoFecha);
        }
        return true;
    }

    private void insertarPorCodigo(NodoABB raiz, NodoABB nuevo) {
        if (nuevo.getElemento().getIdReservacion().compareTo(raiz.getElemento().getIdReservacion()) < 0) {
            if (raiz.getEnlaceIzq() == null) {
                raiz.setEnlaceIzq(nuevo);
            } else {
                insertarPorCodigo(raiz.getEnlaceIzq(), nuevo);
            }
        } else {
            if (raiz.getEnlaceDer() == null) {
                raiz.setEnlaceDer(nuevo);
            } else {
                insertarPorCodigo(raiz.getEnlaceDer(), nuevo);
            }
        }
    }

    private void insertarPorFecha(NodoABB raiz, NodoABB nuevo) {
        if (comparar(nuevo.getElemento(), raiz.getElemento()) < 0) {
            if (raiz.getEnlaceIzq() == null) {
                raiz.setEnlaceIzq(nuevo);
            } else {
                insertarPorFecha(raiz.getEnlaceIzq(), nuevo);
            }
        } else {
            if (raiz.getEnlaceDer() == null) {
                raiz.setEnlaceDer(nuevo);
            } else {
                insertarPorFecha(raiz.getEnlaceDer(), nuevo);
            }
        }
    }

    public void registrarReservacion() {
        String id = JOptionPane.showInputDialog("Digite el código de la reservación:");
        if (id == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String idUsuario = JOptionPane.showInputDialog("Digite la identificación del usuario:");
        if (idUsuario == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String codigoEspacio = JOptionPane.showInputDialog("Digite el código del espacio:");
        if (codigoEspacio == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String fecha = JOptionPane.showInputDialog("Digite la fecha (dd/mm/aaaa):");
        if (fecha == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String horaInicio = JOptionPane.showInputDialog("Digite la hora de inicio:");
        if (horaInicio == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String horaFin = JOptionPane.showInputDialog("Digite la hora de fin:");
        if (horaFin == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String horasTexto = JOptionPane.showInputDialog("Digite la cantidad de horas reservadas:");
        if (horasTexto == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        String tarifaTexto = JOptionPane.showInputDialog("Digite la tarifa por hora:");
        if (tarifaTexto == null) {
            JOptionPane.showMessageDialog(null, "¡Registro cancelado!");
            return;
        }
        if (texto(id).equals("") || texto(idUsuario).equals("") || texto(codigoEspacio).equals("")
                || texto(horaInicio).equals("") || texto(horaFin).equals("")) {
            JOptionPane.showMessageDialog(null, "¡Todos los campos son obligatorios!");
            return;
        }
        int horas;
        double tarifa;
        try {
            horas = Integer.parseInt(texto(horasTexto));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "¡Las horas deben ser un número entero!");
            return;
        }
        try {
            tarifa = Double.parseDouble(texto(tarifaTexto));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "¡La tarifa debe ser un número!");
            return;
        }
        if (horas <= 0 || tarifa < 0) {
            JOptionPane.showMessageDialog(null, "¡Las horas deben ser mayores a cero y la tarifa no puede ser negativa!");
            return;
        }
        Reservacion r = new Reservacion();
        r.setIdReservacion(id);
        r.setIdUsuario(idUsuario);
        r.setCodigoEspacio(codigoEspacio);
        r.setFecha(fecha);
        r.setHoraInicio(horaInicio);
        r.setHoraFin(horaFin);
        r.setHorasReservadas(horas);
        r.setCostoTotal(horas * tarifa);
        if (insertar(r)) {
            JOptionPane.showMessageDialog(null, "¡Reservación guardada en el historial!");
        } else {
            JOptionPane.showMessageDialog(null, mensajeError);
        }
    }

    private NodoABB buscarNodoCodigo(NodoABB raiz, String codigo) {
        if (raiz == null) {
            return null;
        }
        comparaciones++;
        int c = codigo.compareTo(raiz.getElemento().getIdReservacion());
        if (c == 0) {
            return raiz;
        } else if (c < 0) {
            return buscarNodoCodigo(raiz.getEnlaceIzq(), codigo);
        } else {
            return buscarNodoCodigo(raiz.getEnlaceDer(), codigo);
        }
    }

    public Reservacion buscarPorCodigo(String codigo) {
        comparaciones = 0;
        if (codigo == null) {
            return null;
        }
        NodoABB nodo = buscarNodoCodigo(raizCodigo, codigo.trim());
        if (nodo == null) {
            return null;
        } else {
            return nodo.getElemento();
        }
    }

    private String buscarFechaR(NodoABB raiz, int clave) {
        if (raiz == null) {
            return "";
        }
        comparaciones++;
        int k = claveFecha(raiz.getElemento().getFecha());
        if (clave < k) {
            return buscarFechaR(raiz.getEnlaceIzq(), clave);
        } else if (clave > k) {
            return buscarFechaR(raiz.getEnlaceDer(), clave);
        } else {
            encontradas++;
            return buscarFechaR(raiz.getEnlaceIzq(), clave) + detalle(raiz.getElemento()) + "\n"
                    + buscarFechaR(raiz.getEnlaceDer(), clave);
        }
    }

    public String buscarPorFecha(String fecha) {
        mensajeError = "";
        comparaciones = 0;
        encontradas = 0;
        int clave = claveFecha(fecha);
        if (clave == -1) {
            mensajeError = "La fecha no es válida (use dd/mm/aaaa).";
            return null;
        }
        return buscarFechaR(raizFecha, clave);
    }

    public String detalle(Reservacion r) {
        return "ID: " + r.getIdReservacion()
                + " | Usuario: " + r.getIdUsuario()
                + " | Espacio: " + r.getCodigoEspacio()
                + " | Fecha: " + r.getFecha()
                + " | Horario: " + r.getHoraInicio() + " - " + r.getHoraFin()
                + " | Horas: " + r.getHorasReservadas()
                + " | Costo: $" + String.format("%.2f", r.getCostoTotal());
    }

    private String linea(NodoABB nodo) {
        contador++;
        return contador + ". " + detalle(nodo.getElemento()) + "\n";
    }

    private String inOrdenR(NodoABB nodo) {
        if (nodo == null) {
            return "";
        }
        return inOrdenR(nodo.getEnlaceIzq()) + linea(nodo) + inOrdenR(nodo.getEnlaceDer());
    }

    private String preOrdenR(NodoABB nodo) {
        if (nodo == null) {
            return "";
        }
        return linea(nodo) + preOrdenR(nodo.getEnlaceIzq()) + preOrdenR(nodo.getEnlaceDer());
    }

    private String postOrdenR(NodoABB nodo) {
        if (nodo == null) {
            return "";
        }
        return postOrdenR(nodo.getEnlaceIzq()) + postOrdenR(nodo.getEnlaceDer()) + linea(nodo);
    }

    public String inOrden(boolean porFecha) {
        contador = 0;
        return inOrdenR(getRaiz(porFecha));
    }

    public String preOrden(boolean porFecha) {
        contador = 0;
        return preOrdenR(getRaiz(porFecha));
    }

    public String postOrden(boolean porFecha) {
        contador = 0;
        return postOrdenR(getRaiz(porFecha));
    }

    private String etiqueta(NodoABB nodo) {
        return nodo.getElemento().getIdReservacion() + "  (" + nodo.getElemento().getFecha() + ")";
    }

    private String arbolTextoR(NodoABB nodo, String prefijo, String rama, String hijos) {
        String s = prefijo + rama + etiqueta(nodo) + "\n";
        if (nodo.getEnlaceIzq() != null) {
            if (nodo.getEnlaceDer() != null) {
                s = s + arbolTextoR(nodo.getEnlaceIzq(), hijos, "├── Izq: ", hijos + "│   ");
            } else {
                s = s + arbolTextoR(nodo.getEnlaceIzq(), hijos, "└── Izq: ", hijos + "    ");
            }
        }
        if (nodo.getEnlaceDer() != null) {
            s = s + arbolTextoR(nodo.getEnlaceDer(), hijos, "└── Der: ", hijos + "    ");
        }
        return s;
    }

    public String mostrarArbol(boolean porFecha) {
        NodoABB raiz = getRaiz(porFecha);
        if (raiz == null) {
            return "";
        }
        return arbolTextoR(raiz, "", "Raíz: ", "");
    }

    private int contarR(NodoABB nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarR(nodo.getEnlaceIzq()) + contarR(nodo.getEnlaceDer());
    }

    public int contarReservaciones() {
        return contarR(raizCodigo);
    }

    public int contarNodos(NodoABB nodo) {
        return contarR(nodo);
    }

    private int alturaR(NodoABB nodo) {
        if (nodo == null) {
            return 0;
        }
        int izq = alturaR(nodo.getEnlaceIzq());
        int der = alturaR(nodo.getEnlaceDer());
        if (izq > der) {
            return izq + 1;
        } else {
            return der + 1;
        }
    }

    public int altura() {
        return alturaR(raizCodigo);
    }

    private int hojasR(NodoABB nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.getEnlaceIzq() == null && nodo.getEnlaceDer() == null) {
            return 1;
        }
        return hojasR(nodo.getEnlaceIzq()) + hojasR(nodo.getEnlaceDer());
    }

    private int posicionEspacio(String codigo) {
        int x;
        for (x = 0; x < usados; x++) {
            if (espacios[x].equals(codigo)) {
                return x;
            }
        }
        return -1;
    }

    private void acumularEspacios(NodoABB nodo) {
        if (nodo != null) {
            acumularEspacios(nodo.getEnlaceIzq());
            Reservacion r = nodo.getElemento();
            int pos = posicionEspacio(r.getCodigoEspacio());
            if (pos == -1) {
                pos = usados;
                espacios[pos] = r.getCodigoEspacio();
                usados++;
            }
            cantidadEspacio[pos]++;
            horasEspacio[pos] = horasEspacio[pos] + r.getHorasReservadas();
            ingresosEspacio[pos] = ingresosEspacio[pos] + r.getCostoTotal();
            acumularEspacios(nodo.getEnlaceDer());
        }
    }

    public String estadisticas() {
        if (esVacio()) {
            return "";
        }
        int total = contarReservaciones();
        espacios = new String[total];
        cantidadEspacio = new int[total];
        horasEspacio = new int[total];
        ingresosEspacio = new double[total];
        usados = 0;
        acumularEspacios(raizCodigo);
        double ingresos = 0;
        int masUsado = 0;
        int menosUsado = 0;
        String detalleEspacios = "";
        int x;
        for (x = 0; x < usados; x++) {
            ingresos = ingresos + ingresosEspacio[x];
            if (cantidadEspacio[x] > cantidadEspacio[masUsado]) {
                masUsado = x;
            }
            if (cantidadEspacio[x] < cantidadEspacio[menosUsado]) {
                menosUsado = x;
            }
            detalleEspacios = detalleEspacios + "   " + espacios[x] + ":  " + cantidadEspacio[x]
                    + " reservaciones, " + horasEspacio[x] + " horas, $"
                    + String.format("%.2f", ingresosEspacio[x]) + "\n";
        }
        return "Reservaciones en el historial: " + total + "\n"
                + "Altura del árbol: " + altura() + "\n"
                + "Nodos hoja: " + hojasR(raizCodigo) + "\n"
                + "Ingresos acumulados: $" + String.format("%.2f", ingresos) + "\n"
                + "Espacios con reservaciones: " + usados + "\n\n"
                + "Utilización por espacio:\n" + detalleEspacios + "\n"
                + "Espacio más utilizado: " + espacios[masUsado] + " (" + cantidadEspacio[masUsado] + " reservaciones)\n"
                + "Espacio menos utilizado: " + espacios[menosUsado] + " (" + cantidadEspacio[menosUsado] + " reservaciones)";
    }
}
