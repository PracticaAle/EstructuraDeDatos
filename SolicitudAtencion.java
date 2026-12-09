package Datos;

public class SolicitudAtencion {

    private String codigo;
    private String usuario;
    private String motivo;
    private String fecha;
    private String estado;

    public SolicitudAtencion() {
        this.codigo = "";
        this.usuario = "";
        this.motivo = "";
        this.fecha = "";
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

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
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
        sb.append("SolicitudAtencion{");
        sb.append("codigo=").append(codigo);
        sb.append(", usuario=").append(usuario);
        sb.append(", motivo=").append(motivo);
        sb.append(", fecha=").append(fecha);
        sb.append(", estado=").append(estado);
        sb.append('}');
        return sb.toString();
    }

    
}
