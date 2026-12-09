package Datos;

public class Reservacion {

    private String idReservacion;
    private String idUsuario;
    private String codigoEspacio;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private int horasReservadas;
    private double costoTotal;
    private int tarifaPorHora;
    private boolean pagada;

    public Reservacion() {
        this.idReservacion = "";
        this.idUsuario = "";
        this.codigoEspacio = "";
        this.fecha = "";
        this.horaInicio = "";
        this.horaFin = "";
        this.costoTotal = horasReservadas * tarifaPorHora;
        this.pagada = false;
    }

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }

    public String getIdReservacion() {
        return idReservacion;
    }

    public void setIdReservacion(String idReservacion) {
        this.idReservacion = idReservacion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCodigoEspacio() {
        return codigoEspacio;
    }

    public void setCodigoEspacio(String codigoEspacio) {
        this.codigoEspacio = codigoEspacio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public int getHorasReservadas() {
        return horasReservadas;
    }

    public void setHorasReservadas(int horasReservadas) {
        this.horasReservadas = horasReservadas;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }
}
