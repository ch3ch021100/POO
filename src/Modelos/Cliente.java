package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Cliente extends Usuario implements Serializable {
    private String direccion;
    private LinkedList<ViajeCliente> misViajeCliente;

    public Cliente(int id, String nombre, int edad, long telefono, String correo, String direccion) {
        super(id, nombre, edad, telefono, correo);
        this.direccion = direccion;
        this.misViajeCliente = new LinkedList<>();
    }


    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LinkedList<ViajeCliente> getMisViajeCliente() {
        return misViajeCliente;
    }

    public void setMisViajeCliente(LinkedList<ViajeCliente> misViajeCliente) {
        this.misViajeCliente = misViajeCliente;
    }
}
