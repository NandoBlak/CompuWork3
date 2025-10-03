package CompuWork3;

public class EmpleadoPermanente extends Empleado {
    public static final String TIPO = "Empleado Permanente";

    public EmpleadoPermanente(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        super(id, nombre, cargo, salario, añosExperiencia, departamento);
    }
    
}
