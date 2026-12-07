package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Municipio implements Serializable {
    private int id;
    private String nombre;
    private int cantidadHabitantes;
    private String municipio;
    private transient Agencia agencia;
    private LinkedList<ActividadTuristica> misActividadesTuristicas;
    private LinkedList<Trayecto> misTrayectos;
    private LinkedList<Municipio> misMunicipios;
    private LinkedList<Hotel> misHoteles;

    public Municipio(int id, String nombre, int cantidadHabitantes, String municipio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidadHabitantes = cantidadHabitantes;
        this.municipio = municipio;
        this.agencia = agencia;
        LinkedList<ActividadTuristica> misActividadesTuristicas = new LinkedList<>();
        LinkedList<Trayecto> misTrayectos = new LinkedList<>();
        LinkedList<Municipio> misMunicipios = new LinkedList<>();
        LinkedList<Hotel> misHoteles = new LinkedList<>();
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

    public int getCantidadHabitantes() {
        return cantidadHabitantes;
    }

    public void setCantidadHabitantes(int cantidadHabitantes) {
        this.cantidadHabitantes = cantidadHabitantes;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public LinkedList<ActividadTuristica> getMisActividadesTuristicas() {
        return misActividadesTuristicas;
    }

    public void setMisActividadesTuristicas(LinkedList<ActividadTuristica> misActividadesTuristicas) {
        this.misActividadesTuristicas = misActividadesTuristicas;
    }

    public LinkedList<Trayecto> getMisTrayectos() {
        return misTrayectos;
    }

    public void setMisTrayectos(LinkedList<Trayecto> misTrayectos) {
        this.misTrayectos = misTrayectos;
    }

    public LinkedList<Municipio> getMisMunicipios() {
        return misMunicipios;
    }

    public void setMisMunicipios(LinkedList<Municipio> misMunicipios) {
        this.misMunicipios = misMunicipios;
    }

    public LinkedList<Hotel> getMisHoteles() {
        return misHoteles;
    }

    public void setMisHoteles(LinkedList<Hotel> misHoteles) {
        this.misHoteles = misHoteles;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }
}