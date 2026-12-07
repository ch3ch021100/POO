package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class Vuelo implements Serializable {
    private int id;
    private String nombre;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private double costo;
    private transient Vehiculo vehiculo;
    private transient Trayecto trayecto;
    private LinkedList<Itinerario> misItinerarios;

    public Vuelo(int id, String nombre, LocalDateTime fechaInicio, LocalDateTime fechaFin, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.costo = costo;
        this.vehiculo = vehiculo;
        this.trayecto = trayecto;
        LinkedList<Itinerario> misItinerarios = new LinkedList<>();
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

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Trayecto getTrayecto() {
        return trayecto;
    }

    public void setTrayecto(Trayecto trayecto) {
        this.trayecto = trayecto;
    }

    public LinkedList<Itinerario> getMisItinerarios() {
        return misItinerarios;
    }

    public void setMisItinerarios(LinkedList<Itinerario> misItinerarios) {
        this.misItinerarios = misItinerarios;
    }
}
