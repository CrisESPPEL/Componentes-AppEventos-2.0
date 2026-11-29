
package com.cristian.appeventos.componentes;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public abstract class JavaFXTestBase {

    @BeforeAll
    static void iniciarJavaFX() throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(1);

        try {
            Platform.startup(() -> {
                Platform.setImplicitExit(false);
                latch.countDown();
            });

        } catch (IllegalStateException e) {
            // JavaFX ya estaba inicializado.
            Platform.runLater(latch::countDown);
        }

        if (!latch.await(10, TimeUnit.SECONDS)) {
            throw new IllegalStateException(
                    "No se pudo inicializar JavaFX."
            );
        }
    }

    protected <T> T ejecutarEnJavaFX(Callable<T> tarea)
            throws Exception {

        if (Platform.isFxApplicationThread()) {
            return tarea.call();
        }

        FutureTask<T> future = new FutureTask<>(tarea);

        Platform.runLater(future);

        return future.get(10, TimeUnit.SECONDS);
    }
}
