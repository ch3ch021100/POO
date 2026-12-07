package Modelos;


import java.io.Serializable;
import java.util.LinkedList;

public class Itinerario implements Serializable {
    private int id;
    private int orden;
    private transient Viaje viaje;
    private LinkedList<Trayecto> misTrayectos;
    private transient Vuelo vuelo;
    private LinkedList<ItinerarioHabitacion> misItinerarioHabitacion;

    public Itinerario(int id, int orden) {
        this.id = id;
        this.orden = orden;
        this.viaje = viaje;
        this.misTrayectos = new LinkedList<>();
        this.vuelo = vuelo;
        LinkedList<Carro> carros = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public LinkedList<Trayecto> getMisTrayectos() {
        return misTrayectos;
    }

    public void setMisTrayectos(LinkedList<Trayecto> misTrayectos) {
        this.misTrayectos = misTrayectos;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public LinkedList<ItinerarioHabitacion> getMisItinerarioHabitacion() {
        return misItinerarioHabitacion;
    }

    public void setMisItinerarioHabitacion(LinkedList<ItinerarioHabitacion> misItinerarioHabitacion) {
        this.misItinerarioHabitacion = misItinerarioHabitacion;
    }
}
