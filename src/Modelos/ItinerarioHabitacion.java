package Modelos;

import java.io.Serializable;

public class ItinerarioHabitacion implements Serializable {
    private int id;
    private String nombre;
    private transient Itinerario itinerario;
    private transient Habitacion habitacion;

    public ItinerarioHabitacion(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.itinerario = itinerario;
        this.habitacion = habitacion;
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

    public Itinerario getItinerario() {
        return itinerario;
    }

    public void setItinerario(Itinerario itinerario) {
        this.itinerario = itinerario;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
}
