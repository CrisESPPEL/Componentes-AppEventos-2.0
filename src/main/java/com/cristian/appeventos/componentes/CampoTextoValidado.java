
package com.cristian.appeventos.componentes;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Componente visual que agrupa una etiqueta, un campo de texto
 * y un mensaje de validación.
 *
 * <p>Permite consultar y modificar el texto mediante propiedades JavaFX,
 * validar que la entrada no esté vacía y mostrar el resultado
 * visualmente sin que la aplicación consumidora acceda al TextField interno.</p>
 *
 * @author Cristian
 * @version 1.0.0
 */
public class CampoTextoValidado extends VBox {

    private final Label etiqueta = new Label();
    private final TextField campo = new TextField();
    private final Label mensaje = new Label();

    private final StringProperty titulo =
            new SimpleStringProperty(this, "titulo", "");

    private final StringProperty texto =
            new SimpleStringProperty(this, "texto", "");

    private final StringProperty mensajeError =
            new SimpleStringProperty(this, "mensajeError",
                    "Este campo es obligatorio.");

    private final BooleanProperty valido =
            new SimpleBooleanProperty(this, "valido", true);

    /**
     * Construye el componente y configura sus controles internos.
     */
    public CampoTextoValidado() {

        setSpacing(5);
        setAlignment(Pos.CENTER_LEFT);

        campo.setMaxWidth(Double.MAX_VALUE);
        mensaje.getStyleClass().add("campo-mensaje-error");

        getStyleClass().add("campo-texto-validado");

        etiqueta.getStyleClass().add("campo-texto-titulo");

        campo.getStyleClass().add("campo-texto-input");

        mensaje.getStyleClass().add("campo-mensaje-error");

        getChildren().addAll(etiqueta, campo, mensaje);

        // Sincroniza el texto interno con la propiedad pública.
        campo.textProperty().bindBidirectional(texto);

        // Sincroniza el título con la etiqueta.
        etiqueta.textProperty().bind(titulo);

        // Actualiza el mensaje cuando se modifica.
        mensaje.textProperty().bind(mensajeError);

        // Cambia el aspecto cuando varía la validez.
        valido.addListener((observable, anterior, nuevo) ->
                actualizarEstadoVisual());

        // El usuario puede corregir el estado escribiendo de nuevo.
        texto.addListener((observable, anterior, nuevo) -> {
            if (nuevo != null && !nuevo.isBlank()) {
                setValido(true);
            }
        });

        actualizarEstadoVisual();
    }

    /**
     * Comprueba que el campo contiene texto.
     *
     * @return true si el texto no está vacío; false en caso contrario
     */
    public boolean validar() {

        boolean resultado =
                texto.get() != null && !texto.get().isBlank();

        setValido(resultado);

        return resultado;
    }

    /**
     * Limpia el contenido del campo y restablece su estado.
     */
    public void limpiar() {
        setTexto("");
        setValido(true);
    }

    /**
     * Actualiza los estilos visuales del componente.
     */
    private void actualizarEstadoVisual() {

        if (valido.get()) {
            campo.setStyle("");
            mensaje.setVisible(false);
            mensaje.setManaged(false);
        } else {
            campo.setStyle(
                    "-fx-border-color: #d9534f; " +
                            "-fx-border-radius: 4;"
            );
            mensaje.setVisible(true);
            mensaje.setManaged(true);
        }
    }

    public String getTitulo() {
        return titulo.get();
    }

    public void setTitulo(String titulo) {
        this.titulo.set(titulo);
    }

    public StringProperty tituloProperty() {
        return titulo;
    }

    public String getTexto() {
        return texto.get();
    }

    public void setTexto(String texto) {
        this.texto.set(texto == null ? "" : texto);
    }

    public StringProperty textoProperty() {
        return texto;
    }

    public String getMensajeError() {
        return mensajeError.get();
    }

    public void setMensajeError(String mensaje) {
        mensajeError.set(mensaje == null ? "" : mensaje);
    }

    public StringProperty mensajeErrorProperty() {
        return mensajeError;
    }

    public boolean isValido() {
        return valido.get();
    }

    public void setValido(boolean valido) {
        this.valido.set(valido);
    }

    public BooleanProperty validoProperty() {
        return valido;
    }
}
