package Modelos;

import java.io.Serializable;

public class ViajeCliente implements Serializable {
    private int id;
    private String nombre;
    private transient Viaje viaje;
    private transient Cliente cliente;

    public ViajeCliente(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.viaje = viaje;
        this.cliente = cliente;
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

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
