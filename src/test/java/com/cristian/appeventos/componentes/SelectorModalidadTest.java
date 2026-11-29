
package com.cristian.appeventos.componentes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias del componente {@link SelectorModalidad}.
 */
class SelectorModalidadTest extends JavaFXTestBase {

    /**
     * Comprueba que el selector comienza con la modalidad Presencial.
     */
    @Test
    void debeComenzarEnPresencial() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector =
                    new SelectorModalidad();

            assertEquals(
                    "Presencial",
                    selector.getModalidad()
            );

            return null;
        });
    }

    /**
     * Comprueba que se pueden establecer las modalidades Online e Híbrido.
     */
    @Test
    void debePermitirCambiarLaModalidad() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector =
                    new SelectorModalidad();

            selector.setModalidad("Online");

            assertEquals(
                    "Online",
                    selector.getModalidad()
            );

            selector.setModalidad("Híbrido");

            assertEquals(
                    "Híbrido",
                    selector.getModalidad()
            );

            return null;
        });
    }

    /**
     * Comprueba que el selector rechaza modalidades desconocidas.
     */
    @Test
    void debeRechazarUnaModalidadDesconocida() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector =
                    new SelectorModalidad();

            assertThrows(
                    IllegalArgumentException.class,
                    () -> selector.setModalidad("Desconocida")
            );

            return null;
        });
    }
}
