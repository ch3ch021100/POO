import Modelos.Agencia;
import Persistencia.Almacenamiento;
import Persistencia.AlmacenamientoBinario;
import Persistencia.AlmacenamientoJSON;
import Vistas.VistaAgencia;

public class Main {
    public static void main(String[] args) {
        Almacenamiento almacenamiento = new AlmacenamientoJSON();
        Almacenamiento almacenamiento1 = new AlmacenamientoBinario();
        Agencia agencia = null;

        // 1. Intentar cargar datos previos; si no existen, crear la agencia nueva
        try {
            agencia = almacenamiento.cargar();
            System.out.println("Datos cargados correctamente.");
        } catch (Exception e) {
            System.out.println("No se encontraron datos previos (" + e.getMessage() + "). Iniciando nueva agencia...");
            agencia = new Agencia(1, "AgenciaViajes");
        }

        // 2. Ejecutar el menú principal de la agencia
        VistaAgencia vista = new VistaAgencia(agencia);
        vista.menu();

        // 3. Guardar datos al salir del menú
        try {
            almacenamiento.guardar(agencia);
            System.out.println("Datos JSON guardados correctamente.");
        } catch (Exception e) {
            System.out.println("Error al guardar los datos JSON: " + e.getMessage());
        }

        try {
            almacenamiento1.guardar(agencia);
            System.out.println("Datos binarios guardados correctamente.");
        } catch (Exception e) {
            System.out.println("Error al guardar los datos binarios: " + e.getMessage());
        }
    }
}