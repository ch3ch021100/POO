package Modelos;

import java.io.Serializable;

public class PlanViaje implements Serializable {
    private String nombre;
    private int id;
    private transient Plan plan;
    private transient Viaje viaje;

    public PlanViaje(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
        this.plan = plan;
        this.viaje = viaje;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }
}
