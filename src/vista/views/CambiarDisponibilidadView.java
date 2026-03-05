package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import servicio.ClubDeportivo;

public class CambiarDisponibilidadView extends VBox {

    public CambiarDisponibilidadView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Pista");

        CheckBox disponible = new CheckBox("Disponible");

        Button guardar = new Button("Cambiar");

        guardar.setOnAction(e -> {
            try {
                club.cambiarDisponibilidadPista(id.getText(), disponible.isSelected());
                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Disponibilidad cambiada").show();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, disponible, guardar);
    }
}
