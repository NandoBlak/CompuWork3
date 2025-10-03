package CompuWork3;

public class EmpleadoTemporal extends Empleado {
    public static final String TIPO = "Empleado Temporal";

    public EmpleadoTemporal(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        super(id, nombre, cargo, salario, añosExperiencia, departamento);
    }
}
