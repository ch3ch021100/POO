package Modelos;

import java.io.Serializable;

public class ActividadPlan implements Serializable {
    private int id;
    private String nombre;
    private transient ActividadTuristica actividadTuristica;
    private transient Plan plan;

    public ActividadPlan(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.actividadTuristica = actividadTuristica;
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

    public ActividadTuristica getActividadTuristica() {
        return actividadTuristica;
    }

    public void setActividadTuristica(ActividadTuristica actividadTuristica) {
        this.actividadTuristica = actividadTuristica;
    }


    public void setPlan(Plan planEncontrado) {
        
    }
}
