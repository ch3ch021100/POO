package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Hotel implements Serializable {
    private int id;
    private String nombre;
    private int estrellas;
    private String ubicacion;
    private transient Municipio municipio;
    private transient Agencia agencia;
    private LinkedList<Carro> misCarros;
    private LinkedList<Habitacion> misHabitaciones;

    public Hotel(int id, String nombre, int estrellas, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.estrellas = estrellas;
        this.ubicacion = ubicacion;
        this.municipio = municipio;
        this.agencia = agencia;
        this.misCarros = new LinkedList<>();
        this.misHabitaciones = new LinkedList<>();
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

    public int getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(int estrellas) {
        this.estrellas = estrellas;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public LinkedList<Carro> getMisCarros() {
        return misCarros;
    }

    public void setMisCarros(LinkedList<Carro> misCarros) {
        this.misCarros = misCarros;
    }

    public LinkedList<Habitacion> getMisHabitaciones() {
        return misHabitaciones;
    }

    public void setMisHabitaciones(LinkedList<Habitacion> misHabitaciones) {
        this.misHabitaciones = misHabitaciones;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }
}
