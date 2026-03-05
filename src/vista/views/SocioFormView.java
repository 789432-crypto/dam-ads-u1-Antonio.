package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import modelo.Socio;
import modelo.IdObligatorioException;
import servicio.ClubDeportivo;

public class SocioFormView extends VBox {

    public SocioFormView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Socio");

        TextField dni = new TextField();
        dni.setPromptText("DNI");

        TextField nombre = new TextField();
        nombre.setPromptText("Nombre");

        TextField apellidos = new TextField();
        apellidos.setPromptText("Apellidos");

        TextField telefono = new TextField();
        telefono.setPromptText("Teléfono");

        TextField email = new TextField();
        email.setPromptText("Email");

        Button guardar = new Button("Guardar");

        guardar.setOnAction(e -> {
            try {
                Socio s = new Socio(
                        id.getText(),
                        dni.getText(),
                        nombre.getText(),
                        apellidos.getText(),
                        telefono.getText(),
                        email.getText()
                );

                boolean ok = club.altaSocio(s);

                if (!ok) {
                    new Alert(Alert.AlertType.ERROR, "El ID ya existe").show();
                    return;
                }

                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Socio añadido").show();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, dni, nombre, apellidos, telefono, email, guardar);
    }
}
