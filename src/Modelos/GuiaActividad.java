package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class GuiaActividad implements Serializable {
    private int id;
    private String nombre;
    private transient Guia guia;
    private ActividadTuristica actividadTuristica;

    public GuiaActividad(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.guia = guia;
        LinkedList<GuiaActividad> misGuiaActividad = new LinkedList<>();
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

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(Guia guia) {
        this.guia = guia;
    }

    public ActividadTuristica getActividadTuristica() {
        return actividadTuristica;
    }

    public void setActividadTuristica(ActividadTuristica actividadTuristica) {
        this.actividadTuristica = actividadTuristica;
    }
}
