package Modelos;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class Viaje implements Serializable {
    private int id;
    private String nombre;
    private String tipo;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Municipio origen;
    private Municipio destino;
    private transient Agencia agencia;
    private LinkedList<PlanViaje> misPlanViaje;
    private LinkedList<Itinerario> misItinerarios;
    private LinkedList<ViajeCliente> misViajeCliente;

    public Viaje(int id, String nombre, String tipo, LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.agencia = agencia;
        this.origen = origen;
        this.destino = destino;
        this.misPlanViaje = new LinkedList<>();
        this.misItinerarios = new LinkedList<>();
        this.misViajeCliente = new LinkedList<>();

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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public LinkedList<PlanViaje> getMisPlanViaje() {
        return misPlanViaje;
    }

    public void setMisPlanViaje(LinkedList<PlanViaje> misPlanViaje) {
        this.misPlanViaje = misPlanViaje;
    }

    public LinkedList<Itinerario> getMisItinerarios() {
        return misItinerarios;
    }

    public void setMisItinerarios(LinkedList<Itinerario> misItinerarios) {
        this.misItinerarios = misItinerarios;
    }

    public LinkedList<ViajeCliente> getMisViajeCliente() {
        return misViajeCliente;
    }

    public void setMisViajeCliente(LinkedList<ViajeCliente> misViajeCliente) {
        this.misViajeCliente = misViajeCliente;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public Municipio getOrigen() {
        return origen;
    }

    public void setOrigen(Municipio origen) {
        this.origen = origen;
    }

    public Municipio getDestino() {
        return destino;
    }

    public void setDestino(Municipio destino) {
        this.destino = destino;
    }
}
