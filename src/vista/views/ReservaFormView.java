package vista.views;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import modelo.Reserva;
import servicio.ClubDeportivo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.util.StringConverter;

public class ReservaFormView extends VBox {

    public ReservaFormView(ClubDeportivo club, Runnable refrescarUI) {

        setSpacing(10);
        setPadding(new Insets(10));

        TextField id = new TextField();
        id.setPromptText("ID Reserva");

        TextField socio = new TextField();
        socio.setPromptText("ID Socio");

        TextField pista = new TextField();
        pista.setPromptText("ID Pista");

        DatePicker fecha = new DatePicker();
        fecha.setConverter(new StringConverter<LocalDate>() {
            private final DateTimeFormatter f = DateTimeFormatter.ofPattern("d/M/yyyy");

            @Override
            public String toString(LocalDate date) {
                return date != null ? date.format(f) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty())
                        ? LocalDate.parse(string, f)
                        : null;
            }
        });

        TextField hora = new TextField();
        hora.setPromptText("HH:MM");

        TextField duracion = new TextField();
        duracion.setPromptText("Duración (min)");

        TextField precio = new TextField();
        precio.setPromptText("Precio");

        Button guardar = new Button("Crear reserva");

        guardar.setOnAction(e -> {
            try {
                Reserva r = new Reserva(
                        id.getText(),
                        socio.getText(),
                        pista.getText(),
                        fecha.getValue(),
                        LocalTime.parse(hora.getText()),
                        Integer.parseInt(duracion.getText()),
                        Double.parseDouble(precio.getText())
                );

                boolean ok = club.crearReserva(r);

                if (!ok) {
                    new Alert(Alert.AlertType.ERROR, "No se puede crear la reserva").show();
                    return;
                }

                refrescarUI.run();
                new Alert(Alert.AlertType.INFORMATION, "Reserva creada").show();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).show();
            }
        });

        getChildren().addAll(id, socio, pista, fecha, hora, duracion, precio, guardar);
    }
}
