package Persistencia;
import Modelos.Agencia;
public interface Almacenamiento {
    void guardar(Agencia agencia) throws Exception;
    Agencia cargar() throws Exception;

}
