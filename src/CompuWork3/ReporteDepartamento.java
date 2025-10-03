package CompuWork3;
import java.util.Date;

public class ReporteDepartamento {
    private static int contadorReportes = 0;
    private String codigoReporte = "RD-" + (++contadorReportes);
    private int volumenProyectos;
    private Date fechaGeneracion;
    private float tasaExito;

    public ReporteDepartamento(int volumenProyectos, float tasaExito) {
        this.volumenProyectos = volumenProyectos;
        this.tasaExito = tasaExito;
        this.fechaGeneracion = new Date();
    }

    public String getCodigoReporte() {
        return codigoReporte;
    }

    public int getVolumenProyectos() {
        return volumenProyectos;
    }

    public void setVolumenProyectos(int volumenProyectos) {
        this.volumenProyectos = volumenProyectos;
    }

    public java.util.Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public float getTasaExito() {
        return tasaExito;
    }

    public void setTasaExito(float tasaExito) {
        this.tasaExito = tasaExito;
    }
    @Override
    public String toString() {
        return "ReporteDepartamento{" +
                "codigoReporte='" + codigoReporte + '\'' +
                ", volumenProyectos=" + volumenProyectos +
                ", tasaExito=" + tasaExito +
                ", fechaGeneracion=" + fechaGeneracion +
                '}';
    }
}
