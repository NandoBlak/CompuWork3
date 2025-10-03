package CompuWork3;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private String id;
    private String nombre;
    private String ubicacion;
    private String gerente;
    private final ArrayList<Empleado> empleados;

    public Departamento(String id, String nombre, String ubicacion, String gerente) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.gerente = gerente;
        this.empleados = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getGerente() {
        return gerente;
    }

    public void setGerente(String gerente) {
        this.gerente = gerente;
    }

    public int getNumeroEmpleados() {
        return empleados.size();
    }

    public List<Empleado> getEmpleados() {
        return new ArrayList<>(empleados);
    }

    public void agregarEmpleado(Empleado emp) {
        if (emp != null && !empleados.contains(emp)) {
            empleados.add(emp);
        }
    }

    public void eliminarEmpleado(Empleado emp) {
        empleados.remove(emp);
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}
