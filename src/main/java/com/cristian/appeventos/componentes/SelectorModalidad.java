
package com.cristian.appeventos.componentes;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Selector reutilizable de modalidad de celebración.
 *
 * <p>Permite elegir entre Presencial, Online e Híbrido.
 * La selección se expone mediante una StringProperty y los cambios
 * realizados por el usuario generan un ActionEvent.</p>
 *
 * @author Cristian
 * @version 1.0.0
 */
public class SelectorModalidad extends VBox {

    private final Label etiqueta = new Label("Modalidad");

    private final RadioButton presencial =
            new RadioButton("Presencial");

    private final RadioButton online =
            new RadioButton("Online");

    private final RadioButton hibrido =
            new RadioButton("Híbrido");

    private final ToggleGroup grupo = new ToggleGroup();

    private final ReadOnlyStringWrapper modalidad =
            new ReadOnlyStringWrapper(this, "modalidad", "Presencial");

    private EventHandler<ActionEvent> onAction;

    /**
     * Construye el selector y establece Presencial como opción inicial.
     */
    public SelectorModalidad() {

        setSpacing(8);
        setAlignment(Pos.CENTER_LEFT);

        getStyleClass().add("selector-modalidad");

        HBox opciones = new HBox(8);
        opciones.setAlignment(Pos.CENTER_LEFT);
        opciones.getStyleClass().add("modalidad-opciones");

        etiqueta.getStyleClass().add("modalidad-titulo");

        presencial.setToggleGroup(grupo);
        online.setToggleGroup(grupo);
        hibrido.setToggleGroup(grupo);

        presencial.getStyleClass().add("modalidad-opcion");
        online.getStyleClass().add("modalidad-opcion");
        hibrido.getStyleClass().add("modalidad-opcion");

        opciones.getChildren().addAll(
                presencial, online, hibrido
        );

        getChildren().addAll(etiqueta, opciones);

        presencial.setSelected(true);

        grupo.selectedToggleProperty().addListener(
                (observable, anterior, seleccionado) -> {

                    if (seleccionado == null) {
                        return;
                    }

                    String nuevaModalidad =
                            ((RadioButton) seleccionado).getText();

                    if (!nuevaModalidad.equals(modalidad.get())) {
                        modalidad.set(nuevaModalidad);
                        notificarCambio();
                    }
                }
        );

        modalidad.addListener((observable, anterior, nuevo) ->
                seleccionarBoton(nuevo));
    }

    private boolean esModalidadValida(String modalidad) {
        return "Presencial".equals(modalidad)
                || "Online".equals(modalidad)
                || "Híbrido".equals(modalidad);
    }

    /**
     * Actualiza el botón seleccionado a partir del valor de la propiedad.
     *
     * @param valor modalidad que se desea seleccionar
     */
    private void seleccionarBoton(String valor) {

        if (valor == null) {
            throw new IllegalArgumentException(
                    "La modalidad no puede ser nula."
            );
        }

        switch (valor) {
            case "Presencial" -> presencial.setSelected(true);
            case "Online" -> online.setSelected(true);
            case "Híbrido" -> hibrido.setSelected(true);

            default -> throw new IllegalArgumentException(
                    "Modalidad no válida: " + valor
            );
        }
    }

    /**
     * Registra el manejador del evento público del selector.
     *
     * @param manejador acción que se ejecutará al cambiar la modalidad
     */
    public void setOnAction(EventHandler<ActionEvent> manejador) {
        this.onAction = manejador;
    }

    /**
     * Notifica a la aplicación consumidora el cambio de modalidad.
     */
    private void notificarCambio() {
        if (onAction != null) {
            onAction.handle(new ActionEvent(this, this));
        }
    }

    public String getModalidad() {
        return modalidad.get();
    }

    public void setModalidad(String modalidad) {

        if (!esModalidadValida(modalidad)) {
            throw new IllegalArgumentException(
                    "Modalidad no válida: " + modalidad
            );
        }

        this.modalidad.set(modalidad);
    }

    public ReadOnlyStringProperty modalidadProperty() {
        return modalidad.getReadOnlyProperty();
    }

    public String getTitulo() {
        return etiqueta.getText();
    }

    public void setTitulo(String titulo) {
        etiqueta.setText(titulo == null ? "" : titulo);
    }
}
