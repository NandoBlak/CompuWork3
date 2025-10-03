package CompuWork3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Controlador
 */
public class ControladorTest {
    
    private Controlador controlador;
    
    @BeforeEach
    public void setUp() {
        controlador = new Controlador();
    }
    
    // ========== PRUEBAS DE DEPARTAMENTOS ==========
    
    @Test
    public void testCrearDepartamento() {
        boolean resultado = controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        assertTrue(resultado);
        
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        assertNotNull(dept);
        assertEquals("Desarrollo", dept.getNombre());
        assertEquals("Piso 3", dept.getUbicacion());
        assertEquals("Juan Pérez", dept.getGerente());
    }
    
    @Test
    public void testCrearDepartamentoDuplicado() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        boolean resultado = controlador.crearDepartamento("D001", "Marketing", "Piso 2", "Laura Sánchez");
        
        assertFalse(resultado);
        assertEquals(1, controlador.getDepartamentos().size());
    }
    
    @Test
    public void testCrearDepartamentoIdNulo() {
        boolean resultado = controlador.crearDepartamento(null, "Desarrollo", "Piso 3", "Juan Pérez");
        assertFalse(resultado);
    }
    
    @Test
    public void testCrearDepartamentoIdVacio() {
        boolean resultado = controlador.crearDepartamento("", "Desarrollo", "Piso 3", "Juan Pérez");
        assertFalse(resultado);
    }
    
    @Test
    public void testActualizarDepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        boolean resultado = controlador.actualizarDepartamento("D001", "Desarrollo de Software", "Piso 4", "María García");
        
        assertTrue(resultado);
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        assertEquals("Desarrollo de Software", dept.getNombre());
        assertEquals("Piso 4", dept.getUbicacion());
        assertEquals("María García", dept.getGerente());
    }
    
    @Test
    public void testActualizarDepartamentoInexistente() {
        boolean resultado = controlador.actualizarDepartamento("D999", "Desarrollo", "Piso 3", "Juan Pérez");
        assertFalse(resultado);
    }
    
    @Test
    public void testEliminarDepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        boolean resultado = controlador.eliminarDepartamento("D001");
        
        assertTrue(resultado);
        assertNull(controlador.buscarDepartamentoPorId("D001"));
        assertEquals(0, controlador.getDepartamentos().size());
    }
    
    @Test
    public void testEliminarDepartamentoConEmpleados() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, dept);
        
        boolean resultado = controlador.eliminarDepartamento("D001");
        assertTrue(resultado);
        
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        assertNotNull(emp);
        assertNull(emp.getDepartamento());
    }
    
    @Test
    public void testEliminarDepartamentoInexistente() {
        boolean resultado = controlador.eliminarDepartamento("D999");
        assertFalse(resultado);
    }
    
    // ========== PRUEBAS DE EMPLEADOS ==========
    
    @Test
    public void testCrearEmpleadoPermanente() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        
        boolean resultado = controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, dept);
        assertTrue(resultado);
        
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        assertNotNull(emp);
        assertTrue(emp instanceof EmpleadoPermanente);
        assertEquals("María García", emp.getNombre());
        assertEquals(dept, emp.getDepartamento());
    }
    
    @Test
    public void testCrearEmpleadoTemporal() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        
        boolean resultado = controlador.crearEmpleadoTemporal("E001", "Carlos López", "Analista", 3000.0, (byte) 3, dept);
        assertTrue(resultado);
        
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        assertNotNull(emp);
        assertTrue(emp instanceof EmpleadoTemporal);
        assertEquals("Carlos López", emp.getNombre());
    }
    
    @Test
    public void testCrearEmpleadoSinDepartamento() {
        boolean resultado = controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        assertTrue(resultado);
        
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        assertNotNull(emp);
        assertNull(emp.getDepartamento());
    }
    
    @Test
    public void testCrearEmpleadoDuplicado() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        boolean resultado = controlador.crearEmpleadoPermanente("E001", "Carlos López", "Analista", 3000.0, (byte) 3, null);
        
        assertFalse(resultado);
        assertEquals(1, controlador.getEmpleados().size());
    }
    
    @Test
    public void testCrearEmpleadoIdNulo() {
        boolean resultado = controlador.crearEmpleadoPermanente(null, "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        assertFalse(resultado);
    }
    
    @Test
    public void testActualizarEmpleado() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        controlador.crearDepartamento("D002", "Marketing", "Piso 2", "Laura Sánchez");
        Departamento dept1 = controlador.buscarDepartamentoPorId("D001");
        Departamento dept2 = controlador.buscarDepartamentoPorId("D002");
        
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, dept1);
        boolean resultado = controlador.actualizarEmpleado("E001", "María García Pérez", "Senior Developer", 4500.0, (byte) 7, dept2);
        
        assertTrue(resultado);
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        assertEquals("María García Pérez", emp.getNombre());
        assertEquals("Senior Developer", emp.getCargo());
        assertEquals(4500.0, emp.getSalario(), 0.01);
        assertEquals(7, emp.getAñosExperiencia());
        assertEquals(dept2, emp.getDepartamento());
    }
    
    @Test
    public void testActualizarEmpleadoInexistente() {
        boolean resultado = controlador.actualizarEmpleado("E999", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        assertFalse(resultado);
    }
    
    @Test
    public void testEliminarEmpleado() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        boolean resultado = controlador.eliminarEmpleado("E001");
        
        assertTrue(resultado);
        assertNull(controlador.buscarEmpleadoPorId("E001"));
        assertEquals(0, controlador.getEmpleados().size());
    }
    
    @Test
    public void testEliminarEmpleadoConDepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, dept);
        
        assertEquals(1, dept.getNumeroEmpleados());
        
        boolean resultado = controlador.eliminarEmpleado("E001");
        assertTrue(resultado);
        assertEquals(0, dept.getNumeroEmpleados());
    }
    
    @Test
    public void testEliminarEmpleadoInexistente() {
        boolean resultado = controlador.eliminarEmpleado("E999");
        assertFalse(resultado);
    }
    
    // ========== PRUEBAS DE ASIGNACIÓN ==========
    
    @Test
    public void testAsignarEmpleadoADepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        
        boolean resultado = controlador.asignarEmpleadoADepartamento("E001", "D001");
        assertTrue(resultado);
        
        Empleado emp = controlador.buscarEmpleadoPorId("E001");
        Departamento dept = controlador.buscarDepartamentoPorId("D001");
        assertEquals(dept, emp.getDepartamento());
        assertTrue(dept.getEmpleados().contains(emp));
    }
    
    @Test
    public void testAsignarEmpleadoInexistenteADepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        boolean resultado = controlador.asignarEmpleadoADepartamento("E999", "D001");
        assertFalse(resultado);
    }
    
    @Test
    public void testAsignarEmpleadoADepartamentoInexistente() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        boolean resultado = controlador.asignarEmpleadoADepartamento("E001", "D999");
        assertFalse(resultado);
    }
    
    // ========== PRUEBAS DE REPORTES ==========
    
    @Test
    public void testCrearReporteEmpleado() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        boolean resultado = controlador.crearReporteEmpleado("E001", 15, 92.5f);
        
        assertTrue(resultado);
        ReporteEmpleado reporte = controlador.consultarReporteEmpleado("E001");
        assertNotNull(reporte);
        assertEquals(15, reporte.getVolumenProyectos());
        assertEquals(92.5f, reporte.getTasaExito(), 0.01);
    }
    
    @Test
    public void testCrearReporteEmpleadoInexistente() {
        boolean resultado = controlador.crearReporteEmpleado("E999", 15, 92.5f);
        assertFalse(resultado);
    }
    
    @Test
    public void testCrearReporteDepartamento() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        boolean resultado = controlador.crearReporteDepartamento("D001", 50, 88.0f);
        
        assertTrue(resultado);
        ReporteDepartamento reporte = controlador.consultarReporteDepartamento("D001");
        assertNotNull(reporte);
        assertEquals(50, reporte.getVolumenProyectos());
        assertEquals(88.0f, reporte.getTasaExito(), 0.01);
    }
    
    @Test
    public void testCrearReporteDepartamentoInexistente() {
        boolean resultado = controlador.crearReporteDepartamento("D999", 50, 88.0f);
        assertFalse(resultado);
    }
    
    @Test
    public void testConsultarReporteEmpleadoInexistente() {
        ReporteEmpleado reporte = controlador.consultarReporteEmpleado("E999");
        assertNull(reporte);
    }
    
    @Test
    public void testConsultarReporteDepartamentoInexistente() {
        ReporteDepartamento reporte = controlador.consultarReporteDepartamento("D999");
        assertNull(reporte);
    }
    
    @Test
    public void testEliminarEmpleadoEliminaReporte() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        controlador.crearReporteEmpleado("E001", 15, 92.5f);
        
        controlador.eliminarEmpleado("E001");
        
        ReporteEmpleado reporte = controlador.consultarReporteEmpleado("E001");
        assertNull(reporte);
    }
    
    @Test
    public void testEliminarDepartamentoEliminaReporte() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        controlador.crearReporteDepartamento("D001", 50, 88.0f);
        
        controlador.eliminarDepartamento("D001");
        
        ReporteDepartamento reporte = controlador.consultarReporteDepartamento("D001");
        assertNull(reporte);
    }
    
    // ========== PRUEBAS DE LISTAS INMUTABLES ==========
    
    @Test
    public void testGetDepartamentosRetornaListaInmutable() {
        controlador.crearDepartamento("D001", "Desarrollo", "Piso 3", "Juan Pérez");
        var lista = controlador.getDepartamentos();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            lista.clear();
        });
    }
    
    @Test
    public void testGetEmpleadosRetornaListaInmutable() {
        controlador.crearEmpleadoPermanente("E001", "María García", "Desarrolladora", 3500.0, (byte) 5, null);
        var lista = controlador.getEmpleados();
        
        assertThrows(UnsupportedOperationException.class, () -> {
            lista.clear();
        });
    }
}