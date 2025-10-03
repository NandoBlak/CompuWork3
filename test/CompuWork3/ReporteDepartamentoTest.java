package CompuWork3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

/**
 * Pruebas unitarias para la clase ReporteDepartamento
 */
public class ReporteDepartamentoTest {
    
    private ReporteDepartamento reporte;
    
    @BeforeEach
    public void setUp() {
        reporte = new ReporteDepartamento(50, 88.0f);
    }
    
    @Test
    public void testConstructor() {
        assertNotNull(reporte);
        assertEquals(50, reporte.getVolumenProyectos());
        assertEquals(88.0f, reporte.getTasaExito(), 0.01);
        assertNotNull(reporte.getFechaGeneracion());
        assertNotNull(reporte.getCodigoReporte());
    }
    
    @Test
    public void testCodigoReporteUnico() {
        ReporteDepartamento reporte1 = new ReporteDepartamento(30, 75.0f);
        ReporteDepartamento reporte2 = new ReporteDepartamento(40, 80.0f);
        
        assertNotEquals(reporte1.getCodigoReporte(), reporte2.getCodigoReporte());
    }
    
    @Test
    public void testCodigoReporteFormato() {
        String codigo = reporte.getCodigoReporte();
        assertTrue(codigo.startsWith("RD-"));
    }
    
    @Test
    public void testSetVolumenProyectos() {
        reporte.setVolumenProyectos(75);
        assertEquals(75, reporte.getVolumenProyectos());
    }
    
    @Test
    public void testSetTasaExito() {
        reporte.setTasaExito(92.5f);
        assertEquals(92.5f, reporte.getTasaExito(), 0.01);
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
        assertTrue(resultado.contains("ReporteDepartamento"));
        assertTrue(resultado.contains("codigoReporte"));
        assertTrue(resultado.contains("volumenProyectos"));
        assertTrue(resultado.contains("tasaExito"));
        assertTrue(resultado.contains("fechaGeneracion"));
    }
    
    @Test
    public void testVolumenProyectosCero() {
        ReporteDepartamento reporteCero = new ReporteDepartamento(0, 0.0f);
        assertEquals(0, reporteCero.getVolumenProyectos());
        assertEquals(0.0f, reporteCero.getTasaExito(), 0.01);
    }
    
    @Test
    public void testTasaExitoCienPorCiento() {
        ReporteDepartamento reportePerfecto = new ReporteDepartamento(100, 100.0f);
        assertEquals(100.0f, reportePerfecto.getTasaExito(), 0.01);
    }
    
    @Test
    public void testVolumenProyectosAlto() {
        ReporteDepartamento reporteAlto = new ReporteDepartamento(500, 85.5f);
        assertEquals(500, reporteAlto.getVolumenProyectos());
        assertEquals(85.5f, reporteAlto.getTasaExito(), 0.01);
    }
}