package Vistas;

import Modelos.Agencia;
import java.util.Scanner;

public class VistaAgencia {
    private Agencia agencia;

    public VistaAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nBienvenido a " + this.agencia.getNombre());
                System.out.println("1 - Usuarios (Clientes y Guías)");
                System.out.println("2 - Municipios");
                System.out.println("3 - Aerolíneas y Aeronaves");
                System.out.println("4 - Hoteles, Habitaciones y Carros");
                System.out.println("5 - Actividades Turísticas");
                System.out.println("6 - Planes");
                System.out.println("7 - Viajes, Itinerarios y Trayectos");
                System.out.println("8 - Vista Reportes");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    VistaUsuario vistaUsuario = new VistaUsuario(this.agencia);
                    vistaUsuario.menu();
                } else if (opcion == 2) {
                    VistaMunicipio vistaMunicipio = new VistaMunicipio(this.agencia);
                    vistaMunicipio.menu();
                } else if (opcion == 3) {
                    VistaAerolinea vistaAerolinea = new VistaAerolinea(this.agencia);
                    vistaAerolinea.menu();
                } else if (opcion == 4) {
                    VistaHotel vistaHotel = new VistaHotel(this.agencia);
                    vistaHotel.menu();
                } else if (opcion == 5) {
                    VistaActividadTuristica vistaActividadTuristica = new VistaActividadTuristica(this.agencia);
                    vistaActividadTuristica.menu();
                } else if (opcion == 6) {
                    VistaPlan vistaPlan = new VistaPlan(this.agencia);
                    vistaPlan.menu();
                } else if (opcion == 7) {
                    VistaViaje vistaViaje = new VistaViaje(this.agencia);
                    vistaViaje.menu();
                } else if (opcion == 8) {
                    VistaReportes vistaReportes = new VistaReportes(this.agencia);
                    vistaReportes.menu();
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Has ingresado una opción incorrecta");
                teclado.nextLine();
            }
        }
    }
}