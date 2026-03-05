package servicio;

import modelo.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ClubDeportivo {

    private ArrayList<Socio> socios;
    private ArrayList<Pista> pistas;
    private ArrayList<Reserva> reservas;

    public ClubDeportivo() {
        try {
            socios = FicheroTXT.cargarSocios("data/socios.txt");
            pistas = FicheroTXT.cargarPistas("data/pistas.txt");
            reservas = FicheroTXT.cargarReservas("data/reservas.txt");
        } catch (Exception e) {
            socios = new ArrayList<>();
            pistas = new ArrayList<>();
            reservas = new ArrayList<>();
            System.out.println("Error cargando datos: " + e.getMessage());
        }
    }

    public ArrayList<Socio> getSocios() { return socios; }
    public ArrayList<Pista> getPistas() { return pistas; }
    public ArrayList<Reserva> getReservas() { return reservas; }

    // -------- SOCIOS --------

    public boolean altaSocio(Socio socio) {
        for (Socio s : socios) {
            if (s.getIdSocio().equals(socio.getIdSocio())) {
                return false; // ID duplicado
            }
        }
        socios.add(socio);
        guardarSocios();
        return true;
    }

    public void bajaSocio(String idSocio) {
        for (Reserva r : reservas) {
            if (r.getIdSocio().equals(idSocio) &&
                    r.getFecha().isAfter(LocalDate.now())) {
                throw new IllegalStateException("El socio tiene reservas futuras y no puede darse de baja.");
            }
        }
        socios.removeIf(s -> s.getIdSocio().equals(idSocio));
        guardarSocios();
    }

    // -------- PISTAS --------

    public void altaPista(Pista pista) {
        for (Pista p : pistas) {
            if (p.getIdPista().equals(pista.getIdPista())) {
                throw new IllegalArgumentException("El ID de la pista ya existe.");
            }
        }
        pistas.add(pista);
        guardarPistas();
    }

    public void cambiarDisponibilidadPista(String idPista, boolean disponible) {
        for (Pista p : pistas) {
            if (p.getIdPista().equals(idPista)) {
                p.setDisponible(disponible);
                guardarPistas();
                return;
            }
        }
        throw new IllegalArgumentException("Pista no encontrada.");
    }

    // -------- RESERVAS --------

    public boolean crearReserva(Reserva r) {

        // 1. Comprobar que el socio existe
        boolean socioExiste = socios.stream()
                .anyMatch(s -> s.getIdSocio().equals(r.getIdSocio()));
        if (!socioExiste) return false;

        // 2. Comprobar que la pista existe y está disponible
        Pista pista = null;
        for (Pista p : pistas) {
            if (p.getIdPista().equals(r.getIdPista())) {
                pista = p;
                break;
            }
        }
        if (pista == null || !pista.isDisponible()) return false;

        // 3. Comprobar solapes
        for (Reserva res : reservas) {
            if (res.getIdPista().equals(r.getIdPista()) &&
                    res.getFecha().equals(r.getFecha())) {

                LocalTime inicio1 = res.getHoraInicio();
                LocalTime fin1 = inicio1.plusMinutes(res.getDuracionMin());

                LocalTime inicio2 = r.getHoraInicio();
                LocalTime fin2 = inicio2.plusMinutes(r.getDuracionMin());

                boolean solapa = !(fin2.isBefore(inicio1) || inicio2.isAfter(fin1));
                if (solapa) return false;
            }
        }

        reservas.add(r);
        guardarReservas();
        return true;
    }

    public void cancelarReserva(String idReserva) {
        reservas.removeIf(r -> r.getIdReserva().equals(idReserva));
        guardarReservas();
    }

    // -------- PERSISTENCIA --------

    public void guardarSocios() {
        try {
            FicheroTXT.guardarSocios("data/socios.txt", socios);
        } catch (Exception e) {
            System.out.println("Error guardando socios: " + e.getMessage());
        }
    }

    public void guardarPistas() {
        try {
            FicheroTXT.guardarPistas("data/pistas.txt", pistas);
        } catch (Exception e) {
            System.out.println("Error guardando pistas: " + e.getMessage());
        }
    }

    public void guardarReservas() {
        try {
            FicheroTXT.guardarReservas("data/reservas.txt", reservas);
        } catch (Exception e) {
            System.out.println("Error guardando reservas: " + e.getMessage());
        }
    }
}
