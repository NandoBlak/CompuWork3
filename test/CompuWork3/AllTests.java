package CompuWork3;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/**
 * Suite de pruebas que ejecuta todas las pruebas unitarias del proyecto
 */
@Suite
@SelectClasses({
    EmpleadoTest.class,
    DepartamentoTest.class,
    ControladorTest.class,
    ReporteEmpleadoTest.class,
    ReporteDepartamentoTest.class
})
public class AllTests {
    // Esta clase permanece vacía, se usa solo como holder para la suite
}