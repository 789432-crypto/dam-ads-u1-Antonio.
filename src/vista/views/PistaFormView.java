package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import modelo.Pista;
import modelo.IdObligatorioException;
import servicio.ClubDeportivo;

public class PistaFormView extends VBox {

    public PistaFormView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Pista");

        TextField deporte = new TextField();
        deporte.setPromptText("Deporte");

        TextField descripcion = new TextField();
        descripcion.setPromptText("Descripción");

        CheckBox disponible = new CheckBox("Disponible");

        Button guardar = new Button("Guardar");

        guardar.setOnAction(e -> {
            try {
                Pista p = new Pista(
                        id.getText(),
                        deporte.getText(),
                        descripcion.getText(),
                        disponible.isSelected()
                );

                club.altaPista(p);
                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Pista añadida").show();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, deporte, descripcion, disponible, guardar);
    }
}
