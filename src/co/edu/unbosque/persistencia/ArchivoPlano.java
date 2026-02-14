package co.edu.unbosque.persistencia;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoPlano {

    private static final String ARCHIVO = "pacientes.txt";

    public static void escribir(String linea) {
        try (FileWriter fw = new FileWriter(ARCHIVO, true)) {
            fw.write(linea + "\n");
        } catch (IOException e) {
            System.out.println("Error escribiendo archivo.");
        }
    }

    public static List<String> leer() {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String l;
            while ((l = br.readLine()) != null) {
                lineas.add(l);
            }
        } catch (IOException e) {
            // archivo aún no existe
        }
        return lineas;
    }

    public static void sobrescribir(List<String> lineas) {
        try (FileWriter fw = new FileWriter(ARCHIVO)) {
            for (String l : lineas) {
                fw.write(l + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error sobrescribiendo archivo.");
        }
    }
}
