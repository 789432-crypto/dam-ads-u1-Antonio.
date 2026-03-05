package servicio;

import modelo.Pista;
import modelo.Reserva;
import modelo.Socio;
import java.io.*;
import java.util.ArrayList;

public class FicheroTXT {

    public static ArrayList<Socio> cargarSocios(String ruta) throws Exception {
        ArrayList<Socio> lista = new ArrayList<>();

        File f = new File(ruta);
        if (!f.exists()) return lista; // si no existe, devolvemos lista vacía

        BufferedReader br = new BufferedReader(new FileReader(f));
        String linea;

        while ((linea = br.readLine()) != null) {
            if (!linea.isBlank()) {
                lista.add(Socio.fromString(linea));
            }
        }

        br.close();
        return lista;
    }

    public static ArrayList<Pista> cargarPistas(String ruta) throws Exception {
        ArrayList<Pista> lista = new ArrayList<>();

        File f = new File(ruta);
        if (!f.exists()) return lista;

        BufferedReader br = new BufferedReader(new FileReader(f));
        String linea;

        while ((linea = br.readLine()) != null) {
            if (!linea.isBlank()) {
                lista.add(Pista.fromString(linea));
            }
        }

        br.close();
        return lista;
    }

    public static ArrayList<Reserva> cargarReservas(String ruta) throws Exception {
        ArrayList<Reserva> lista = new ArrayList<>();

        File f = new File(ruta);
        if (!f.exists()) return lista;

        BufferedReader br = new BufferedReader(new FileReader(f));
        String linea;

        while ((linea = br.readLine()) != null) {
            if (!linea.isBlank()) {
                lista.add(Reserva.fromString(linea));
            }
        }

        br.close();
        return lista;
    }

    public static void guardarSocios(String ruta, ArrayList<Socio> socios) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));

        for (Socio s : socios) {
            bw.write(s.toString());
            bw.newLine();
        }

        bw.close();
    }

    public static void guardarPistas(String ruta, ArrayList<Pista> pistas) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));

        for (Pista p : pistas) {
            bw.write(p.toString());
            bw.newLine();
        }

        bw.close();
    }

    public static void guardarReservas(String ruta, ArrayList<Reserva> reservas) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(ruta));

        for (Reserva r : reservas) {
            bw.write(r.toString());
            bw.newLine();
        }

        bw.close();
    }


}
