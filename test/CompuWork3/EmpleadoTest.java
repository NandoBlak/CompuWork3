package CompuWork3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Empleado
 */
public class EmpleadoTest {
    
    private Empleado empleado;
    private Departamento departamento;
    
    @BeforeEach
    public void setUp() {
        departamento = new Departamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        empleado = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, departamento);
    }
    
    @Test
    public void testConstructorConDepartamento() {
        assertNotNull(empleado);
        assertEquals("E001", empleado.getId());
        assertEquals("María García", empleado.getNombre());
        assertEquals("Desarrolladora", empleado.getCargo());
        assertEquals(3500.0, empleado.getSalario(), 0.01);
        assertEquals(5, empleado.getAñosExperiencia());
        assertEquals(departamento, empleado.getDepartamento());
    }
    
    @Test
    public void testConstructorSinDepartamento() {
        Empleado emp = new Empleado("E002", "Carlos López", "Analista", 3000.0, (byte) 3);
        assertNotNull(emp);
        assertNull(emp.getDepartamento());
    }
    
    @Test
    public void testSettersYGetters() {
        empleado.setId("E999");
        assertEquals("E999", empleado.getId());
        
        empleado.setNombre("Ana Martínez");
        assertEquals("Ana Martínez", empleado.getNombre());
        
        empleado.setCargo("Gerente");
        assertEquals("Gerente", empleado.getCargo());
        
        empleado.setSalario(5000.0);
        assertEquals(5000.0, empleado.getSalario(), 0.01);
        
        empleado.setAñosExperiencia((byte) 10);
        assertEquals(10, empleado.getAñosExperiencia());
    }
    
    @Test
    public void testSetDepartamento() {
        Departamento nuevoDept = new Departamento("D002", "Marketing", "Piso 2", "Laura Sánchez");
        empleado.setDepartamento(nuevoDept);
        
        assertEquals(nuevoDept, empleado.getDepartamento());
        assertTrue(nuevoDept.getEmpleados().contains(empleado));
        assertFalse(departamento.getEmpleados().contains(empleado));
    }
    
    @Test
    public void testSetDepartamentoNull() {
        empleado.setDepartamento(null);
        assertNull(empleado.getDepartamento());
        assertFalse(departamento.getEmpleados().contains(empleado));
    }
    
    @Test
    public void testToString() {
        String resultado = empleado.toString();
        assertTrue(resultado.contains("María García"));
        assertTrue(resultado.contains("E001"));
    }
}