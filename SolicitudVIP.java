package Datos;

public class SolicitudVIP {

    private String codigo;
    private String usuario;
    private String fecha;
    private String prioridad;
    private String estado;

    public SolicitudVIP() {
        this.codigo = "";
        this.usuario = "";
        this.fecha = "";
        this.prioridad = "";
        this.estado = "";
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SolicitudVIP{");
        sb.append("codigo=").append(codigo);
        sb.append(", usuario=").append(usuario);
        sb.append(", fecha=").append(fecha);
        sb.append(", prioridad=").append(prioridad);
        sb.append(", estado=").append(estado);
        sb.append('}');
        return sb.toString();
    }

}
