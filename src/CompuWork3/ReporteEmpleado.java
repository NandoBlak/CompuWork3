package CompuWork3;
import java.util.Date;

public class ReporteEmpleado {
    private static int contadorReportes = 0;
    private String codigoReporte = "RE-" + (++contadorReportes);
    private int volumenProyectos;
    private float tasaExito;
    private Date fechaGeneracion;

    public ReporteEmpleado(int volumenProyectos, float tasaExito) {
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

    public float getTasaExito() {
        return tasaExito;
    }

    public void setTasaExito(float tasaExito) {
        this.tasaExito = tasaExito;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }
    @Override
    public String toString() {
        return "ReporteEmpleado{" +
                "codigoReporte='" + codigoReporte + '\'' +
                ", volumenProyectos=" + volumenProyectos +
                ", tasaExito=" + tasaExito +
                ", fechaGeneracion=" + fechaGeneracion +
                '}';
    }
}
