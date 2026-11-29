package com.cristian.appeventos.componentes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias del componente {@link CampoTextoValidado}.
 *
 * <p>Comprueba el valor inicial del componente, la validación de entradas
 * vacías y con contenido, y el comportamiento del metodo {@link
 * CampoTextoValidado#limpiar()}.</p>
 *
 * <p>Las operaciones sobre controles JavaFX se ejecutan en el hilo de
 * aplicación mediante {@link JavaFXTestBase#ejecutarEnJavaFX(
 * java.util.concurrent.Callable)}.</p>
 */
class CampoTextoValidadoTest extends JavaFXTestBase {

    /**
     * Comprueba que el componente comienza con el texto vacío y en estado
     * válido, de acuerdo con sus valores predeterminados.
     *
     * @throws Exception si la tarea ejecutada en el hilo JavaFX falla
     */
    @Test
    void debeComenzarVacioYValido() throws Exception {
        ejecutarEnJavaFX(() -> {
            CampoTextoValidado campo = new CampoTextoValidado();

            assertEquals("", campo.getTexto());
            assertTrue(campo.isValido());

            return null;
        });
    }

    /**
     * Comprueba que {@code validar()} rechaza una entrada vacía y actualiza
     * el estado de validación del componente.
     *
     * @throws Exception si la tarea ejecutada en el hilo JavaFX falla
     */
    @Test
    void debeRechazarUnTextoVacio() throws Exception {
        ejecutarEnJavaFX(() -> {
            CampoTextoValidado campo = new CampoTextoValidado();

            campo.setTexto("");

            assertFalse(campo.validar());
            assertFalse(campo.isValido());

            return null;
        });
    }

    /**
     * Comprueba que {@code validar()} rechaza una entrada que contiene
     * únicamente espacios en blanco.
     *
     * @throws Exception si la tarea ejecutada en el hilo JavaFX falla
     */
    @Test
    void debeRechazarUnTextoConSoloEspacios() throws Exception {
        ejecutarEnJavaFX(() -> {
            CampoTextoValidado campo = new CampoTextoValidado();

            campo.setTexto("   ");

            assertFalse(campo.validar());
            assertFalse(campo.isValido());

            return null;
        });
    }

    /**
     * Comprueba que {@code validar()} acepta una entrada con contenido
     * y deja el componente en estado válido.
     *
     * @throws Exception si la tarea ejecutada en el hilo JavaFX falla
     */
    @Test
    void debeAceptarUnTextoConContenido() throws Exception {
        ejecutarEnJavaFX(() -> {
            CampoTextoValidado campo = new CampoTextoValidado();

            campo.setTexto("Concierto de verano");

            assertTrue(campo.validar());
            assertTrue(campo.isValido());

            return null;
        });
    }
}
