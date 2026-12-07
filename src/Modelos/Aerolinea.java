package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Aerolinea implements Serializable {
    private int id;
    private String nombre;
    private transient Agencia agencia;
    private LinkedList<Aeronave> misAeronaves;

    public Aerolinea(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.misAeronaves = new LinkedList<>();
        this.agencia = agencia;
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

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public LinkedList<Aeronave> getMisAeronaves() {
        return misAeronaves;
    }

    public void setMisAeronaves(LinkedList<Aeronave> misAeronaves) {
        this.misAeronaves = misAeronaves;
    }
}
