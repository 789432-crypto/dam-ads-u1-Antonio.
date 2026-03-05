package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import servicio.ClubDeportivo;

public class BajaSocioView extends VBox {

    public BajaSocioView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Socio");

        Button borrar = new Button("Eliminar");

        borrar.setOnAction(e -> {
            try {
                club.bajaSocio(id.getText());
                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Socio eliminado").show();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, borrar);
    }
}
