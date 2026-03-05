package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import servicio.ClubDeportivo;

public class CancelarReservaView extends VBox {

    public CancelarReservaView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Reserva");

        Button borrar = new Button("Cancelar");

        borrar.setOnAction(e -> {
            try {
                club.cancelarReserva(id.getText());
                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Reserva cancelada").show();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, borrar);
    }
}
