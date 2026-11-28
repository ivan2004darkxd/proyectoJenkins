package example;
import org.junit.Test;
import static org.junit.Assert.*;

public class MiClaseTest {

    @Test
    public void testLunes() {
        assertTrue(MiClase.dia_laboral("Lunes"));
    }

    @Test
    public void testMartes() {
        assertTrue(MiClase.dia_laboral("Martes"));
    }

    @Test
    public void testMiercoles() {
        assertTrue(MiClase.dia_laboral("Miercoles"));
    }

    @Test
    public void testJueves() {
        assertTrue(MiClase.dia_laboral("Jueves"));
    }

    @Test
    public void testViernes() {
        assertTrue(MiClase.dia_laboral("Viernes"));
    }

    @Test
    public void testSabado() {
        assertFalse(MiClase.dia_laboral("Sabado"));
    }

    @Test
    public void testDomingo() {
        assertFalse(MiClase.dia_laboral("Domingo"));
    }

    @Test
    public void testDiaInvalido() {
        assertFalse(MiClase.dia_laboral("Hola"));
        assertFalse(MiClase.dia_laboral(""));
        assertFalse(MiClase.dia_laboral("luñes"));
    }
}
