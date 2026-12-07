package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Guia extends Usuario implements Serializable {
    private String especialidad;
    private LinkedList<GuiaActividad> misGuiaActividad;

    public Guia(int id, String nombre, int edad, long telefono, String correo, String especialidad) {
        super(id, nombre, edad, telefono, correo);
        this.especialidad = especialidad;
        LinkedList<GuiaActividad> misGuiaActividad = new LinkedList<>();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public LinkedList<GuiaActividad> getMisGuiaActividad() {
        return misGuiaActividad;
    }

    public void setMisGuiaActividad(LinkedList<GuiaActividad> misGuiaActividad) {
        this.misGuiaActividad = misGuiaActividad;
    }
}
