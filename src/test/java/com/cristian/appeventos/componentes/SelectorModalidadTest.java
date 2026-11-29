
package com.cristian.appeventos.componentes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SelectorModalidadTest extends JavaFXTestBase {

    @Test
    void debeComenzarEnPresencial() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector = new SelectorModalidad();

            assertEquals("Presencial", selector.getModalidad());

            return null;
        });
    }

    @Test
    void debePermitirCambiarLaModalidad() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector = new SelectorModalidad();

            selector.setModalidad("Online");

            assertEquals("Online", selector.getModalidad());

            selector.setModalidad("Híbrido");

            assertEquals("Híbrido", selector.getModalidad());

            return null;
        });
    }

    @Test
    void debeRechazarUnaModalidadDesconocida() throws Exception {

        ejecutarEnJavaFX(() -> {

            SelectorModalidad selector = new SelectorModalidad();

            assertThrows(
                    IllegalArgumentException.class,
                    () -> selector.setModalidad("Desconocida")
            );

            return null;
        });
    }
}
