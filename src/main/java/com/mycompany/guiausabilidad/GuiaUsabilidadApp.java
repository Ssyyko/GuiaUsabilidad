package com.mycompany.guiausabilidad;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Accordion;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Resultado de aprendizaje a revisar:
 * usabilidad e interfaces.
 */
public class GuiaUsabilidadApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(14));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f8fafc, #e2e8f0);");

        Label titulo = new Label("Guia de usabilidad");
        titulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");

        Label subtitulo = new Label("Resumen visual de reglas basicas para hacer interfaces mas claras y faciles de usar.");
        subtitulo.setStyle("-fx-font-size: 14px; -fx-text-fill: #475569;");

        VBox cabecera = new VBox(6, titulo, subtitulo);
        root.setTop(cabecera);

        Accordion acordeon = new Accordion(
                crearApartado("1. Claridad", "Los textos, botones y mensajes deben entenderse a la primera.", "Bien: 'Guardar cambios'  |  Mal: 'Ejecutar proceso'"),
                crearApartado("2. Consistencia", "Los mismos colores, posiciones y acciones deben repetirse en toda la app.", "Bien: todos los botones de aceptar verdes."),
                crearApartado("3. Retroalimentacion", "El usuario tiene que saber si algo ha salido bien o mal.", "Bien: mostrar un mensaje de guardado correcto."),
                crearApartado("4. Prevencion de errores", "Conviene bloquear o avisar antes de cometer errores faciles.", "Bien: pedir confirmacion antes de borrar."),
                crearApartado("5. Accesibilidad", "Debe haber contraste, tamano legible y controles faciles de pulsar.", "Bien: texto oscuro sobre fondo claro."),
                crearApartado("6. Simplicidad", "No meter demasiadas cosas a la vez ayuda a orientarse mejor.", "Bien: separar el contenido en bloques.")
        );
        acordeon.setExpandedPane(acordeon.getPanes().get(0));

        VBox contenido = new VBox(12, crearEjemploVisual(), acordeon);
        ScrollPane scroll = new ScrollPane(contenido);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        root.setCenter(scroll);

        Scene scene = new Scene(root, 960, 680);
        stage.setTitle("GuiaUsabilidad");
        stage.setScene(scene);
        stage.show();
    }

    private TitledPane crearApartado(String titulo, String explicacion, String ejemplo) {
        Label texto = new Label(explicacion + "\n\n" + ejemplo);
        texto.setWrapText(true);
        texto.setStyle("-fx-font-size: 14px; -fx-text-fill: #0f172a;");

        VBox caja = new VBox(texto);
        caja.setPadding(new Insets(12));
        caja.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1;");

        TitledPane panel = new TitledPane(titulo, caja);
        panel.setAnimated(false);
        return panel;
    }

    private HBox crearEjemploVisual() {
        VBox correcto = new VBox(8,
                new Label("Ejemplo correcto"),
                crearTarjeta(Color.web("#dcfce7"), "Guardar", Color.BLACK),
                crearTarjeta(Color.web("#dbeafe"), "Volver", Color.BLACK)
        );
        correcto.setPadding(new Insets(12));
        correcto.setStyle("-fx-background-color: white; -fx-border-color: #86efac;");

        VBox incorrecto = new VBox(8,
                new Label("Ejemplo incorrecto"),
                crearTarjeta(Color.web("#f8fafc"), "???", Color.web("#e2e8f0")),
                crearTarjeta(Color.web("#f8fafc"), "...", Color.web("#cbd5e1"))
        );
        incorrecto.setPadding(new Insets(12));
        incorrecto.setStyle("-fx-background-color: white; -fx-border-color: #fca5a5;");

        HBox caja = new HBox(12, correcto, incorrecto);
        caja.setAlignment(Pos.CENTER);
        HBox.setHgrow(correcto, Priority.ALWAYS);
        HBox.setHgrow(incorrecto, Priority.ALWAYS);
        return caja;
    }

    private StackPane crearTarjeta(Color fondo, String texto, Color textoColor) {
        Rectangle rectangulo = new Rectangle(240, 70, fondo);
        rectangulo.setArcWidth(18);
        rectangulo.setArcHeight(18);
        rectangulo.setStroke(Color.web("#94a3b8"));

        Label label = new Label(texto);
        label.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        label.setTextFill(textoColor);

        return new StackPane(rectangulo, label);
    }
}
