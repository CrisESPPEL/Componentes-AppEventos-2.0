
package com.cristian.appeventos.componentes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValoracionEventoTest extends JavaFXTestBase {

    @Test
    void debeTenerValorInicialCinco() throws Exception {

        ejecutarEnJavaFX(() -> {

            ValoracionEvento valoracion = new ValoracionEvento();

            assertEquals(5, valoracion.getValor());

            return null;
        });
    }

    @Test
    void debePermitirCambiarElValor() throws Exception {

        ejecutarEnJavaFX(() -> {

            ValoracionEvento valoracion = new ValoracionEvento();

            valoracion.setValor(8);

            assertEquals(8, valoracion.getValor());

            return null;
        });
    }

    @Test
    void debeLimitarElValorAlMaximo() throws Exception {

        ejecutarEnJavaFX(() -> {

            ValoracionEvento valoracion = new ValoracionEvento();

            valoracion.setValor(15);

            assertEquals(10, valoracion.getValor());

            return null;
        });
    }

    @Test
    void debeRechazarUnIntervaloIncorrecto() throws Exception {

        ejecutarEnJavaFX(() -> {

            ValoracionEvento valoracion = new ValoracionEvento();

            assertThrows(
                    IllegalArgumentException.class,
                    () -> valoracion.setMinimo(11)
            );

            return null;
        });
    }
}
