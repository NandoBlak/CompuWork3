package CompuWork3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Controlador {
    private final Map<String, Departamento> departamentos = new LinkedHashMap<>();
    private final Map<String, Empleado> empleados = new LinkedHashMap<>();
    private final Map<String, ReporteEmpleado> reportesEmpleados = new HashMap<>();
    private final Map<String, ReporteDepartamento> reportesDepartamentos = new HashMap<>();

    public List<Departamento> getDepartamentos() {
        return Collections.unmodifiableList(new ArrayList<>(departamentos.values()));
    }

    public List<Empleado> getEmpleados() {
        return Collections.unmodifiableList(new ArrayList<>(empleados.values()));
    }

    public Empleado buscarEmpleadoPorId(String id) {
        return empleados.get(id);
    }

    public Departamento buscarDepartamentoPorId(String id) {
        return departamentos.get(id);
    }

    public boolean crearDepartamento(String id, String nombre, String ubicacion, String gerente) {
        if (id == null || id.isBlank() || departamentos.containsKey(id)) {
            return false;
        }
        Departamento departamento = new Departamento(id, nombre, ubicacion, gerente);
        departamentos.put(id, departamento);
        return true;
    }

    public boolean actualizarDepartamento(String id, String nombre, String ubicacion, String gerente) {
        Departamento departamento = departamentos.get(id);
        if (departamento == null) {
            return false;
        }
        departamento.setNombre(nombre);
        departamento.setUbicacion(ubicacion);
        departamento.setGerente(gerente);
        return true;
    }

    public boolean eliminarDepartamento(String id) {
        Departamento departamento = departamentos.remove(id);
        if (departamento == null) {
            return false;
        }
        for (Empleado empleado : new ArrayList<>(departamento.getEmpleados())) {
            empleado.setDepartamento(null);
        }
        reportesDepartamentos.remove(id);
        return true;
    }

    public boolean crearEmpleadoPermanente(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        if (id == null || id.isBlank() || empleados.containsKey(id)) {
            return false;
        }
        EmpleadoPermanente nuevoEmpleado = new EmpleadoPermanente(id, nombre, cargo, salario, añosExperiencia, null);
        empleados.put(id, nuevoEmpleado);
        if (departamento != null) {
            nuevoEmpleado.setDepartamento(departamento);
        }
        return true;
    }

    public boolean crearEmpleadoTemporal(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        if (id == null || id.isBlank() || empleados.containsKey(id)) {
            return false;
        }
        EmpleadoTemporal nuevoEmpleado = new EmpleadoTemporal(id, nombre, cargo, salario, añosExperiencia, null);
        empleados.put(id, nuevoEmpleado);
        if (departamento != null) {
            nuevoEmpleado.setDepartamento(departamento);
        }
        return true;
    }

    public boolean actualizarEmpleado(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        Empleado empleado = empleados.get(id);
        if (empleado == null) {
            return false;
        }
        empleado.setNombre(nombre);
        empleado.setCargo(cargo);
        empleado.setSalario(salario);
        empleado.setAñosExperiencia(añosExperiencia);
        empleado.setDepartamento(departamento);
        return true;
    }

    public boolean eliminarEmpleado(String id) {
        Empleado empleado = empleados.remove(id);
        if (empleado == null) {
            return false;
        }
        if (empleado.getDepartamento() != null) {
            empleado.getDepartamento().eliminarEmpleado(empleado);
        }
        reportesEmpleados.remove(id);
        return true;
    }

    public boolean asignarEmpleadoADepartamento(String idEmpleado, String idDepartamento) {
        Empleado emp = empleados.get(idEmpleado);
        Departamento dept = departamentos.get(idDepartamento);
        if (emp != null && dept != null) {
            emp.setDepartamento(dept);
            return true;
        }
        return false;
    }

    public boolean crearReporteEmpleado(String idEmpleado, int volumenProyectos, float tasaExito) {
        if (!empleados.containsKey(idEmpleado)) {
            return false;
        }
        reportesEmpleados.put(idEmpleado, new ReporteEmpleado(volumenProyectos, tasaExito));
        return true;
    }

    public boolean crearReporteDepartamento(String idDepartamento, int volumenProyectos, float tasaExito) {
        if (!departamentos.containsKey(idDepartamento)) {
            return false;
        }
        reportesDepartamentos.put(idDepartamento, new ReporteDepartamento(volumenProyectos, tasaExito));
        return true;
    }

    public ReporteEmpleado consultarReporteEmpleado(String idEmpleado) {
        return reportesEmpleados.get(idEmpleado);
    }

    public ReporteDepartamento consultarReporteDepartamento(String idDepartamento) {
        return reportesDepartamentos.get(idDepartamento);
    }
}

