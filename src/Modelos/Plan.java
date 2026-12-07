package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Plan implements Serializable {
    private String nombre;
    private int id;
    private boolean personalizado;
    private transient Agencia agencia;
    private LinkedList<ActividadPlan> misActividadPlan;
    private LinkedList<PlanViaje> misPlanViaje;

    public Plan(String nombre, int id, boolean personalizado) {
        this.nombre = nombre;
        this.id = id;
        this.personalizado = personalizado;
        this.agencia = agencia;
        LinkedList<ActividadPlan> misActividadPlan = new LinkedList<>();
        LinkedList<PlanViaje> misPlanViaje = new LinkedList<>();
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

    public boolean isPersonalizado() {
        return personalizado;
    }

    public void setPersonalizado(boolean personalizado) {
        this.personalizado = personalizado;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public LinkedList<ActividadPlan> getMisActividadPlan() {
        return misActividadPlan;
    }

    public void setMisActividadPlan(LinkedList<ActividadPlan> misActividadPlan) {
        this.misActividadPlan = misActividadPlan;
    }

    public LinkedList<PlanViaje> getMisPlanViaje() {
        return misPlanViaje;
    }

    public void setMisPlanViaje(LinkedList<PlanViaje> misPlanViaje) {
        this.misPlanViaje = misPlanViaje;
    }
}
