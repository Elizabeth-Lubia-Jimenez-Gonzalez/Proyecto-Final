package com.lubiasystem.projectshoestorearchives.utilidades;

import com.lubiasystem.projectshoestorearchives.clases.ShoeStore;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private static final String RUTA = "inventario_zapatos.txt";
    private static final String ARCHIVO_CONFIG = "config.txt";

    public static void guardarUno(ShoeStore z) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA, true))) {
            writer.write(z.toString());
            writer.newLine();
        } catch (IOException e) {
            throw new IOException("\n" + "Error logging to history: " + e.getMessage());
        }
    }

    public static List<String> leerArchivo() throws IOException {
        List<String> lineas = new ArrayList<>();
        File archivo = new File(RUTA);

        if (!archivo.exists()) return lineas;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;

    }

    public static String obtenerPassword() {
        File archivo = new File(ARCHIVO_CONFIG);
        try {
            if (!archivo.exists()) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {
                    writer.print("zapatos123");
                }
                return "zapatos123";
            }
            try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                return reader.readLine();
            }
        } catch (IOException e) {
            return "zapatos123";
        }
    }

    public static void borrarArchivo() throws IOException {
        File archivo = new File(RUTA);
        if (archivo.exists()) {
            if (!archivo.delete()) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(archivo))) {

                }
            }
        }
    }
}



