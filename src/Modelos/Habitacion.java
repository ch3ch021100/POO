package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Habitacion implements Serializable {
    private int id;
    private String nombre;
    private String tipo; //Sencila, suite, doble
    private double costoNoche;
    private LinkedList<ItinerarioHabitacion> misItinerarioHabitacion;

    public Habitacion(int id, String nombre, String tipo, double costoNoche) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.costoNoche = costoNoche;
        this.misItinerarioHabitacion = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getCostoNoche() {
        return costoNoche;
    }

    public void setCostoNoche(double costoNoche) {
        this.costoNoche = costoNoche;
    }

    public LinkedList<ItinerarioHabitacion> getMisItinerarioHabitacion() {
        return misItinerarioHabitacion;
    }

    public void setMisItinerarioHabitacion(LinkedList<ItinerarioHabitacion> misItinerarioHabitacion) {
        this.misItinerarioHabitacion = misItinerarioHabitacion;
    }
}