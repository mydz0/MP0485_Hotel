/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JRootPane;
import modelo.Habitacion;
import persistencia.FicheroHabitaciones;

/**
 *
 * @author steph
 */
public class Hotel {

    private static ArrayList<Habitacion> habitaciones = new ArrayList<>();

    public static void guardar() {
        FicheroHabitaciones.guardar(habitaciones);

    }

    public static void cargar() {
        habitaciones = FicheroHabitaciones.cargar();
    }

    public static void registrarHabitacion(Habitacion h) {
        //Añadir una Habitacion con sus datos. Disponible por defecto. 
        boolean existe = false;

        for (Habitacion h1 : habitaciones) {
            if (h1.getNumero() == h.getNumero()) {
                JOptionPane.showMessageDialog(null, "La habitación ya existe", "Error", JRootPane.ERROR_DIALOG);
                existe = true;
                break;
            }
        }

        if (!existe) {
            habitaciones.add(h);
            guardar();
            JOptionPane.showMessageDialog(null, "La habitación se ha registrado correctamente", "Info", JRootPane.INFORMATION_DIALOG);
        }
    }

    public static Habitacion buscarHabitacion(int numero) {
        //Pedir el número para localizarla y mostrar sus detalles
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == (numero)) {
                return h;
            }
        }

        JOptionPane.showMessageDialog(null, "La habitación no está registrada", "error", JRootPane.ERROR_DIALOG);
        return null;
    }

    public static void eliminarHabitacion(int numero) {
        //Pedir el número para localizarla y eliminar
        boolean existe = false;

        //recorrer el array para ver si existe
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == (numero)) {
                habitaciones.remove(h);
                guardar();
                existe = true;
                break;
            }
        }

        if (!existe) {
            JOptionPane.showMessageDialog(null, "Habitación no existe", "error", JRootPane.ERROR_DIALOG);
        }
    }

    public static void cambiarDisponibilidad(int numero) {
        //Reservar o liberar una Habitacion por su número.
        //recorrer primero la lista y ver la disponibilidad de la habitacion
        //comprobar que la habitacion existe
        boolean existe = false;


        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero && h.isDisponible()) {
                h.setDisponible(false);
                guardar();
                existe = true;
                break;
            } else if (h.getNumero() == numero && !h.isDisponible()) {          
                h.setDisponible(true);
                guardar();
                existe = true;
                break;
            }
        }

        if (!existe) {
            JOptionPane.showMessageDialog(null, "Habitación no existe", "info", JRootPane.INFORMATION_DIALOG);
        }

    }

    public static ArrayList<Habitacion> listarHabitaciones() {
        //Mostrar las habitaciones.
        //Inicializar la lista para poder usar el return
        //leer archivo, si el archivo está vacío devuelve lista null

        if (habitaciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Lista vacía", "info", JRootPane.INFORMATION_DIALOG);
        }

        return habitaciones;

    }
}
