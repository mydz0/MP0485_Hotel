/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import modelo.Habitacion;

/**
 *
 * @author steph
 */
public class FicheroHabitaciones {
    //primero ruta directorio
    //crear directorio si no existe
    //crear fichero
    //rutaArchivo

    private static String rutaProyecto = System.getProperty("user.dir");
    private static String separador = File.separator;
    private static String rutaCarpeta = rutaProyecto + separador + "data";
    private static File folder = new File(rutaCarpeta);
    private static String rutaArchivo = rutaCarpeta + separador + "habitaciones.txt";
    private static File file = new File(rutaArchivo);

    public FicheroHabitaciones(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;

    }

    public static void guardar(ArrayList<Habitacion> habitaciones) {
        try {
            if (!folder.exists()) {
                folder.mkdirs();
            }

            if (!file.exists()) {
                file.createNewFile();
            }

            //file writer, bufferedWriter, new line, flush
            FileWriter fw = new FileWriter(file, false);
            BufferedWriter bw = new BufferedWriter(fw);
            for (Habitacion h : habitaciones) {
                bw.write(h.toString());
                bw.newLine();
                bw.flush();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public static ArrayList<Habitacion> cargar() {
        ArrayList<Habitacion> listar = new ArrayList<>();
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            //leer toda la lista de habitaciones
            String line;
            while ((line = br.readLine()) != null) {
                String[] info = line.split(";");
                Habitacion h = new Habitacion(Integer.parseInt(info[0]), info[1], Integer.parseInt(info[2]), Boolean.parseBoolean(info[3]));
                listar.add(h);
            }
            br.close();
            return listar;

        } catch (IOException e) {
            System.out.println("Error");
        }

        return listar;
    }

}
