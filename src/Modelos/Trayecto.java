package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Trayecto implements Serializable {
    private int id;
    private String nombre;
    private double costo;
    private String tipo;
    private Aerolinea aerolinea;
    private Aeronave aeronave;
    private Carro carro;
    private Hotel hotel;
    private transient Municipio municipioOrigen;
    private transient Municipio municipioDestino;
    private LinkedList<Vuelo> misVuelos;
    private LinkedList<Itinerario> misItinerarios;

    public Trayecto(int id, String nombre, double costo, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.carro = carro;
        this.hotel = hotel;
        this.municipioOrigen = municipioOrigen;
        this.municipioDestino = municipioDestino;
        this.tipo = tipo;
        this.aeronave = aeronave;
        this.aerolinea = aerolinea;
        this.misVuelos = new LinkedList<>();
        this.misItinerarios = new LinkedList<>();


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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Aerolinea getAerolinea() {
        return aerolinea;
    }

    public void setAerolinea(Aerolinea aerolinea) {
        this.aerolinea = aerolinea;
    }

    public Aeronave getAeronave() {
        return aeronave;
    }

    public void setAeronave(Aeronave aeronave) {
        this.aeronave = aeronave;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
}
