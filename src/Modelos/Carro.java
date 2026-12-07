package Modelos;

import java.io.Serializable;

public class Carro extends Vehiculo implements Serializable {
    private transient Hotel hotel;

    public Carro(int id, String marca, String modelo, String color, int pasajeros, double peso) {
        super(id, marca, modelo, color, pasajeros, peso);
        this.hotel = hotel;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
}
