package CompuWork3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

/**
 * Pruebas unitarias para la clase ReporteEmpleado
 */
public class ReporteEmpleadoTest {
    
    private ReporteEmpleado reporte;
    
    @BeforeEach
    public void setUp() {
        reporte = new ReporteEmpleado(15, 92.5f);
    }
    
    @Test
    public void testConstructor() {
        assertNotNull(reporte);
        assertEquals(15, reporte.getVolumenProyectos());
        assertEquals(92.5f, reporte.getTasaExito(), 0.01);
        assertNotNull(reporte.getFechaGeneracion());
        assertNotNull(reporte.getCodigoReporte());
    }
    
    @Test
    public void testCodigoReporteUnico() {
        ReporteEmpleado reporte1 = new ReporteEmpleado(10, 85.0f);
        ReporteEmpleado reporte2 = new ReporteEmpleado(20, 90.0f);
        
        assertNotEquals(reporte1.getCodigoReporte(), reporte2.getCodigoReporte());
    }
    
    @Test
    public void testCodigoReporteFormato() {
        String codigo = reporte.getCodigoReporte();
        assertTrue(codigo.startsWith("RE-"));
    }
    
    @Test
    public void testSetVolumenProyectos() {
        reporte.setVolumenProyectos(25);
        assertEquals(25, reporte.getVolumenProyectos());
    }
    
    @Test
    public void testSetTasaExito() {
        reporte.setTasaExito(95.5f);
        assertEquals(95.5f, reporte.getTasaExito(), 0.01);
    }
    
    @Test
    public void testFechaGeneracionNoNula() {
        assertNotNull(reporte.getFechaGeneracion());
    }
    
    @Test
    public void testFechaGeneracionReciente() {
        Date ahora = new Date();
        Date fechaReporte = reporte.getFechaGeneracion();
        
        // La fecha del reporte debe ser muy cercana a la fecha actual
        long diferencia = Math.abs(ahora.getTime() - fechaReporte.getTime());
        assertTrue(diferencia < 5000); // Menos de 5 segundos de diferencia
    }
    
    @Test
    public void testToString() {
        String resultado = reporte.toString();
        assertTrue(resultado.contains("ReporteEmpleado"));
        assertTrue(resultado.contains("codigoReporte"));
        assertTrue(resultado.contains("volumenProyectos"));
        assertTrue(resultado.contains("tasaExito"));
        assertTrue(resultado.contains("fechaGeneracion"));
    }
    
    @Test
    public void testVolumenProyectosCero() {
        ReporteEmpleado reporteCero = new ReporteEmpleado(0, 0.0f);
        assertEquals(0, reporteCero.getVolumenProyectos());
        assertEquals(0.0f, reporteCero.getTasaExito(), 0.01);
    }
    
    @Test
    public void testTasaExitoCienPorCiento() {
        ReporteEmpleado reportePerfecto = new ReporteEmpleado(10, 100.0f);
        assertEquals(100.0f, reportePerfecto.getTasaExito(), 0.01);
    }
}