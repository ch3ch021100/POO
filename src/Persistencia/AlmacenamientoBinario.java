package Persistencia;

import Modelos.Agencia;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class AlmacenamientoBinario implements Almacenamiento {

    private final String ruta = "agencia.dat";

    @Override
    public void guardar(Agencia agencia) throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.ruta))) {
            oos.writeObject(agencia);
        }
    }

    @Override
    public Agencia cargar() throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(this.ruta))) {
            return (Agencia) ois.readObject();
        }
    }
}