
package CompuWork3;

public class Empleado {
    private String id;
    private String nombre;
    private String cargo;
    private double salario;
    private byte añosExperiencia;
    private Departamento departamento;

    public Empleado(String id, String nombre, String cargo, double salario, byte añosExperiencia, Departamento departamento) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
        this.añosExperiencia = añosExperiencia;
        this.departamento = departamento;
    }

    public Empleado(String id, String nombre, String cargo, double salario, byte añosExperiencia) {
        this(id, nombre, cargo, salario, añosExperiencia, null);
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

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public byte getAñosExperiencia() {
        return añosExperiencia;
    }

    public void setAñosExperiencia(byte añosExperiencia) {
        this.añosExperiencia = añosExperiencia;
    }

    public Departamento getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(Departamento departamento) {
        if (this.departamento != null) {
            this.departamento.eliminarEmpleado(this);
        }
        this.departamento = departamento;
        if (departamento != null) {
            departamento.agregarEmpleado(this);
        }
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}
