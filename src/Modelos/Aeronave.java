package Modelos;

import java.io.Serializable;

public class Aeronave extends Vehiculo implements Serializable {
    private transient Aerolinea aerolinea;

    public Aeronave(int id, String marca, String modelo, String color, int pasajeros, double peso) {
        super(id, marca, modelo, color, pasajeros, peso);
        this.aerolinea = aerolinea;
    }

    public Aerolinea getAerolinea() {
        return aerolinea;
    }

    public void setAerolinea(Aerolinea aerolinea) {
        this.aerolinea = aerolinea;
    }
}

