
package com.cristian.appeventos.componentes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Componente visual reutilizable para seleccionar una valoración numérica.
 *
 * <p>Encapsula un Slider y una etiqueta que muestra el valor actual.
 * Permite configurar el título, el valor mínimo y máximo y consultar
 * los cambios mediante propiedades JavaFX.</p>
 *
 * <p>El componente genera un ActionEvent público cuando el usuario
 * modifica la valoración.</p>
 *
 * @author Cristian
 * @version 1.0.0
 */
public class ValoracionEvento extends VBox {

    private final Slider slider = new Slider();

    private final Label etiquetaValor = new Label();

    private final IntegerProperty minimo =
            new SimpleIntegerProperty(this, "minimo", 1);

    private final IntegerProperty maximo =
            new SimpleIntegerProperty(this, "maximo", 10);

    private final IntegerProperty valor =
            new SimpleIntegerProperty(this, "valor", 5);

    private final StringProperty titulo =
            new SimpleStringProperty(this, "titulo", "Valoración");

    private EventHandler<ActionEvent> onAction;

    /**
     * Construye el componente con los valores predeterminados.
     *
     * <p>El intervalo inicial es de 1 a 10 y el valor inicial es 5.</p>
     */
    public ValoracionEvento() {

        setSpacing(6);
        setAlignment(Pos.CENTER_LEFT);

        HBox fila = new HBox(10);
        fila.setAlignment(Pos.CENTER_LEFT);

        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);
        slider.setMajorTickUnit(1);
        slider.setMinorTickCount(0);
        slider.setSnapToTicks(true);
        slider.setBlockIncrement(1);

        HBox.setHgrow(slider, Priority.ALWAYS);
        slider.setMaxWidth(Double.MAX_VALUE);

        Label etiquetaTitulo = new Label();
        etiquetaTitulo.textProperty().bind(titulo);

        getStyleClass().add("valoracion-evento");
        etiquetaTitulo.getStyleClass().add("valoracion-titulo");
        slider.getStyleClass().add("valoracion-slider");
        etiquetaValor.getStyleClass().add("valoracion-valor");

        etiquetaValor.setMinWidth(38);
        etiquetaValor.setPrefHeight(30);
        etiquetaValor.setAlignment(Pos.CENTER);

        fila.getChildren().addAll(slider, etiquetaValor);
        getChildren().addAll(etiquetaTitulo, fila);

        // Sincronización entre la propiedad pública y el Slider interno.
        slider.minProperty().bind(minimo);
        slider.maxProperty().bind(maximo);

        slider.valueProperty().addListener(
                (observable, anterior, nuevo) -> {
                    int nuevoValor = (int) Math.round(nuevo.doubleValue());

                    if (valor.get() != nuevoValor) {
                        valor.set(nuevoValor);
                        notificarCambio();
                    }
                }
        );

        valor.addListener((observable, anterior, nuevo) -> {
            int limitado = limitar(nuevo.intValue());

            if (limitado != nuevo.intValue()) {
                valor.set(limitado);
                return;
            }

            if (Math.round(slider.getValue()) != limitado) {
                slider.setValue(limitado);
            }

            etiquetaValor.setText(String.valueOf(limitado));
        });

        minimo.addListener((observable, anterior, nuevo) ->
                actualizarLimites());

        maximo.addListener((observable, anterior, nuevo) ->
                actualizarLimites());

        slider.setValue(5);
        etiquetaValor.setText("5");
    }

    /**
     * Limita un valor al intervalo permitido.
     *
     * @param numero valor que se desea comprobar
     * @return valor dentro del intervalo configurado
     */
    private int limitar(int numero) {
        return Math.max(minimo.get(), Math.min(maximo.get(), numero));
    }

    /**
     * Actualiza los límites del Slider y ajusta el valor actual.
     */
    private void actualizarLimites() {

        if (minimo.get() > maximo.get()) {
            throw new IllegalArgumentException(
                    "El valor mínimo no puede superar al máximo."
            );
        }

        setValor(limitar(valor.get()));

        actualizarEscala();
    }

    /**
     * Ajusta las marcas del Slider al intervalo configurado.
     */
    private void actualizarEscala() {
        slider.setMajorTickUnit(1);
    }

    /**
     * Registra el manejador que recibirá el evento público del componente.
     *
     * @param manejador acción que se ejecutará cuando cambie la valoración
     */
    public void setOnAction(EventHandler<ActionEvent> manejador) {
        this.onAction = manejador;
    }

    /**
     * Notifica a la aplicación consumidora un cambio realizado por el usuario.
     */
    private void notificarCambio() {
        if (onAction != null) {
            onAction.handle(new ActionEvent(this, this));
        }
    }

    public int getValor() {
        return valor.get();
    }

    public void setValor(int valor) {
        this.valor.set(limitar(valor));
    }

    public IntegerProperty valorProperty() {
        return valor;
    }

    public int getMinimo() {
        return minimo.get();
    }

    public void setMinimo(int minimo) {
        if (minimo > getMaximo()) {
            throw new IllegalArgumentException(
                    "El mínimo no puede superar al máximo."
            );
        }
        this.minimo.set(minimo);
    }

    public IntegerProperty minimoProperty() {
        return minimo;
    }

    public int getMaximo() {
        return maximo.get();
    }

    public void setMaximo(int maximo) {
        if (maximo < getMinimo()) {
            throw new IllegalArgumentException(
                    "El máximo no puede ser inferior al mínimo."
            );
        }
        this.maximo.set(maximo);
    }

    public IntegerProperty maximoProperty() {
        return maximo;
    }

    public String getTitulo() {
        return titulo.get();
    }

    public void setTitulo(String titulo) {
        this.titulo.set(titulo == null ? "" : titulo);
    }

    public StringProperty tituloProperty() {
        return titulo;
    }
}
