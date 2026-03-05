package vista;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import servicio.ClubDeportivo;
import vista.views.*;

public class MainApp extends Application {

    private ClubDeportivo club;
    private DashboardView dashboard;

    @Override
    public void start(Stage stage) {

        club = new ClubDeportivo();
        dashboard = new DashboardView(club);

        BorderPane root = new BorderPane();
        root.setTop(crearMenu(root));
        root.setCenter(dashboard);

        Scene scene = new Scene(root, 900, 600);
        stage.setScene(scene);
        stage.setTitle("Gestor Club Deportivo");
        stage.show();
    }

    private MenuBar crearMenu(BorderPane root) {

        MenuBar menu = new MenuBar();

        // ===== SOCIOS =====
        Menu menuSocios = new Menu("Socios");

        MenuItem altaSocio = new MenuItem("Alta socio");
        altaSocio.setOnAction(e -> {
            root.setCenter(new SocioFormView(club, () -> dashboard.refrescar(club)));
        });

        MenuItem bajaSocio = new MenuItem("Baja socio");
        bajaSocio.setOnAction(e -> {
            root.setCenter(new BajaSocioView(club, () -> dashboard.refrescar(club)));
        });

        menuSocios.getItems().addAll(altaSocio, bajaSocio);

        // ===== PISTAS =====
        Menu menuPistas = new Menu("Pistas");

        MenuItem altaPista = new MenuItem("Alta pista");
        altaPista.setOnAction(e -> {
            root.setCenter(new PistaFormView(club, () -> dashboard.refrescar(club)));
        });

        MenuItem cambiarDisp = new MenuItem("Cambiar disponibilidad");
        cambiarDisp.setOnAction(e -> {
            root.setCenter(new CambiarDisponibilidadView(club, () -> dashboard.refrescar(club)));
        });

        menuPistas.getItems().addAll(altaPista, cambiarDisp);

        // ===== RESERVAS =====
        Menu menuReservas = new Menu("Reservas");

        MenuItem crearReserva = new MenuItem("Crear reserva");
        crearReserva.setOnAction(e -> {
            root.setCenter(new ReservaFormView(club, () -> dashboard.refrescar(club)));
        });

        MenuItem cancelarReserva = new MenuItem("Cancelar reserva");
        cancelarReserva.setOnAction(e -> {
            root.setCenter(new CancelarReservaView(club, () -> dashboard.refrescar(club)));
        });

        menuReservas.getItems().addAll(crearReserva, cancelarReserva);

        // ===== VISTA PRINCIPAL =====
        Menu menuVer = new Menu("Ver");

        MenuItem verDashboard = new MenuItem("Resumen");
        verDashboard.setOnAction(e -> {
            root.setCenter(dashboard);
            dashboard.refrescar(club);
        });

        menuVer.getItems().add(verDashboard);

        // Añadir menús
        menu.getMenus().addAll(menuSocios, menuPistas, menuReservas, menuVer);

        return menu;
    }

    @Override
    public void stop() {
        // Guardar datos al cerrar
        club.guardarSocios();
        club.guardarPistas();
        club.guardarReservas();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
