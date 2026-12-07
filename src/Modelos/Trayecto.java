package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Trayecto implements Serializable {
    private int id;
    private String nombre;
    private double costo;
    private transient Municipio municipioOrigen;
    private transient Municipio municipioDestino;
    private LinkedList<Vuelo> misVuelos;
    private LinkedList<Itinerario> misItinerarios;

    public Trayecto(int id, String nombre, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.municipioOrigen = municipioOrigen;
        this.municipioDestino = municipioDestino;
        LinkedList<Vuelo> misVuelos = new LinkedList<>();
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

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Municipio getMunicipioOrigen() {
        return municipioOrigen;
    }

    public void setMunicipioOrigen(Municipio municipioOrigen) {
        this.municipioOrigen = municipioOrigen;
    }

    public Municipio getMunicipioDestino() {
        return municipioDestino;
    }

    public void setMunicipioDestino(Municipio municipioDestino) {
        this.municipioDestino = municipioDestino;
    }

    public LinkedList<Vuelo> getMisVuelos() {
        return misVuelos;
    }

    public void setMisVuelos(LinkedList<Vuelo> misVuelos) {
        this.misVuelos = misVuelos;
    }

    public LinkedList<Itinerario> getMisItinerarios() {
        return misItinerarios;
    }

    public void setMisItinerarios(LinkedList<Itinerario> misItinerarios) {
        this.misItinerarios = misItinerarios;
    }
}
