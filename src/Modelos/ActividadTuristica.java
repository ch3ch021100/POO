package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class ActividadTuristica implements Serializable {
    private int id;
    private String nombre;
    private double precio;
    private transient Municipio municipio;
    private LinkedList<Guia> misGuias;
    private LinkedList<GuiaActividad> misGuiaActividad;
    private LinkedList<ActividadPlan> misActividadPlan;

    public ActividadTuristica(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.municipio = municipio;
        misGuias = new LinkedList<>();
        misGuiaActividad = new LinkedList<>();
        misActividadPlan = new LinkedList<>();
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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public LinkedList<Guia> getMisGuias() {
        return misGuias;
    }

    public void setMisGuias(LinkedList<Guia> misGuias) {
        this.misGuias = misGuias;
    }

    public LinkedList<GuiaActividad> getMisGuiaActividad() {
        return misGuiaActividad;
    }

    public void setMisGuiaActividad(LinkedList<GuiaActividad> misGuiaActividad) {
        this.misGuiaActividad = misGuiaActividad;
    }

    public LinkedList<ActividadPlan> getMisActividadPlan() {
        return misActividadPlan;
    }

    public void setMisActividadPlan(LinkedList<ActividadPlan> misActividadPlan) {
        this.misActividadPlan = misActividadPlan;
    }
}
