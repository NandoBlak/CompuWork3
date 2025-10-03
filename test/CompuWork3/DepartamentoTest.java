package CompuWork3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Departamento
 */
public class DepartamentoTest {
    
    private Departamento departamento;
    
    @BeforeEach
    public void setUp() {
        departamento = new Departamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
    }
    
    @Test
    public void testConstructor() {
        assertNotNull(departamento);
        assertEquals("D001", departamento.getId());
        assertEquals("Desarrollo", departamento.getNombre());
        assertEquals("Piso 3", departamento.getUbicacion());
        assertEquals("Juan Pérez", departamento.getGerente());
        assertEquals(0, departamento.getNumeroEmpleados());
    }
    
    @Test
    public void testSettersYGetters() {
        departamento.setId("D999");
        assertEquals("D999", departamento.getId());
        
        departamento.setNombre("Marketing");
        assertEquals("Marketing", departamento.getNombre());
        
        departamento.setUbicacion("Piso 5");
        assertEquals("Piso 5", departamento.getUbicacion());
        
        departamento.setGerente("Laura Sánchez");
        assertEquals("Laura Sánchez", departamento.getGerente());
    }
    
    @Test
    public void testAgregarEmpleado() {
        Empleado emp1 = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5);
        departamento.agregarEmpleado(emp1);
        
        assertEquals(1, departamento.getNumeroEmpleados());
        assertTrue(departamento.getEmpleados().contains(emp1));
    }
    
    @Test
    public void testAgregarEmpleadoDuplicado() {
        Empleado emp1 = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5);
        departamento.agregarEmpleado(emp1);
        departamento.agregarEmpleado(emp1); // Intentar agregar el mismo empleado
        
        assertEquals(1, departamento.getNumeroEmpleados());
    }
    
    @Test
    public void testAgregarEmpleadoNull() {
        departamento.agregarEmpleado(null);
        assertEquals(0, departamento.getNumeroEmpleados());
    }
    
    @Test
    public void testEliminarEmpleado() {
        Empleado emp1 = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5);
        departamento.agregarEmpleado(emp1);
        assertEquals(1, departamento.getNumeroEmpleados());
        
        departamento.eliminarEmpleado(emp1);
        assertEquals(0, departamento.getNumeroEmpleados());
        assertFalse(departamento.getEmpleados().contains(emp1));
    }
    
    @Test
    public void testGetEmpleadosRetornaCopiaSinModificar() {
        Empleado emp1 = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5);
        departamento.agregarEmpleado(emp1);
        
        var listaEmpleados = departamento.getEmpleados();
        listaEmpleados.clear(); // Intentar modificar la lista retornada
        
        // La lista interna no debe modificarse
        assertEquals(1, departamento.getNumeroEmpleados());
    }
    
    @Test
    public void testAgregarMultiplesEmpleados() {
        Empleado emp1 = new Empleado("E001", "María García", "Desarrolladora", 3500.0, (byte) 5);
        Empleado emp2 = new Empleado("E002", "Carlos López", "Analista", 3000.0, (byte) 3);
        Empleado emp3 = new Empleado("E003", "Ana Martínez", "Tester", 2800.0, (byte) 2);
        
        departamento.agregarEmpleado(emp1);
        departamento.agregarEmpleado(emp2);
        departamento.agregarEmpleado(emp3);
        
        assertEquals(3, departamento.getNumeroEmpleados());
        assertTrue(departamento.getEmpleados().contains(emp1));
        assertTrue(departamento.getEmpleados().contains(emp2));
        assertTrue(departamento.getEmpleados().contains(emp3));
    }
    
    @Test
    public void testToString() {
        String resultado = departamento.toString();
        assertTrue(resultado.contains("Desarrollo"));
        assertTrue(resultado.contains("D001"));
    }
}