package vista.views;

import servicio.ClubDeportivo;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import modelo.Socio;
import modelo.Reserva;
import modelo.Pista;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;

public class DashboardView extends BorderPane {

    private TableView<Socio> tablaSocios;
    private TableView<Pista> tablaPistas;
    private TableView<Reserva> tablaReservas;

    public DashboardView(ClubDeportivo club) {

        setPadding(new Insets(10));
        setTop(new Label("Resumen"));

        // ================= SOCIOS =================
        tablaSocios = new TableView<>();
        TableColumn<Socio, String> c1 = new TableColumn<>("ID");
        c1.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Socio, String> c2 = new TableColumn<>("Nombre");
        c2.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getNombre()));
        tablaSocios.getColumns().addAll(c1, c2);
        tablaSocios.setItems(FXCollections.observableArrayList(club.getSocios()));

        // ================= PISTAS =================
        tablaPistas = new TableView<>();
        TableColumn<Pista, String> p1 = new TableColumn<>("ID");
        p1.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Pista, String> p2 = new TableColumn<>("Deporte");
        p2.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getDeporte()));
        TableColumn<Pista, String> p3 = new TableColumn<>("Disponible");
        p3.setCellValueFactory(p -> new SimpleStringProperty(String.valueOf(p.getValue().isDisponible())));
        tablaPistas.getColumns().addAll(p1, p2, p3);
        tablaPistas.setItems(FXCollections.observableArrayList(club.getPistas()));

        // ================= RESERVAS =================
        tablaReservas = new TableView<>();
        TableColumn<Reserva, String> r1 = new TableColumn<>("ID");
        r1.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getIdReserva()));
        TableColumn<Reserva, String> r2 = new TableColumn<>("Socio");
        r2.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Reserva, String> r3 = new TableColumn<>("Pista");
        r3.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Reserva, String> r4 = new TableColumn<>("Fecha");
        r4.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getFecha().toString()));
        TableColumn<Reserva, String> r5 = new TableColumn<>("Inicio");
        r5.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getHoraInicio().toString()));
        TableColumn<Reserva, String> r6 = new TableColumn<>("Min");
        r6.setCellValueFactory(p -> new SimpleStringProperty(String.valueOf(p.getValue().getDuracionMin())));
        tablaReservas.getColumns().addAll(r1, r2, r3, r4, r5, r6);
        tablaReservas.setItems(FXCollections.observableArrayList(club.getReservas()));

        // Layout
        BorderPane center = new BorderPane();
        center.setTop(new Label("Socios"));
        center.setCenter(tablaSocios);

        BorderPane right = new BorderPane();
        right.setTop(new Label("Pistas"));
        right.setCenter(tablaPistas);

        setCenter(center);
        setRight(right);
        setBottom(tablaReservas);
    }

    public void refrescar(ClubDeportivo club) {
        tablaSocios.setItems(FXCollections.observableArrayList(club.getSocios()));
        tablaPistas.setItems(FXCollections.observableArrayList(club.getPistas()));
        tablaReservas.setItems(FXCollections.observableArrayList(club.getReservas()));
    }
}
