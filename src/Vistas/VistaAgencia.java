package Vistas;

import Modelos.*;

import java.util.Scanner;

public class VistaAgencia {
    Agencia agencia;
    public VistaAgencia(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try{
                System.out.println("Bienvenido a la" + agencia.getNombre());
                System.out.println("1 - Usuarios");
                System.out.println("2 - Municipios");
                System.out.println("3 - Aerolineas y Aeronaves");
                System.out.println("4 - Hoteles, Habitaciones y Carros ");
                System.out.println("5 - Activdades Turisticas");
                System.out.println("6 - Planes");
                System.out.println("7 - Viajes y Trayectos");
                System.out.println("8 - Vista Reportes");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion=teclado.nextInt();
                if(opcion==1) {
                    VistaUsuario vistaUsuario = new VistaUsuario(agencia);
                    vistaUsuario.menu();
                }
                else if (opcion == 2){
                    VistaMunicipio vistaMunicipio = new VistaMunicipio(agencia);
                    vistaMunicipio.menu();
                }
                else if (opcion == 3){
                    VistaAerolinea vistaAerolinea = new VistaAerolinea(agencia);
                    vistaAerolinea.menu();
                }
                else if (opcion == 4){
                    VistaHotel VistaHotel = new VistaHotel(agencia);
                    VistaHotel.menu();
                }
                else if (opcion == 5){
                    VistaActividadTuristica VistaActividadTuristica = new VistaActividadTuristica(agencia);
                    VistaActividadTuristica.menu();
                }
                else if (opcion == 6){
                    VistaPlan VistaPlan = new VistaPlan(agencia);
                    VistaPlan.menu();
                }
                else if (opcion == 7){
                    VistaViaje VistaViaje = new VistaViaje(agencia);
                    VistaViaje.menu();
                }
                else if (opcion == 8){
                    VistaReportes VistaReportes = new VistaReportes(agencia);
                    VistaReportes.menu();
                }
                else if (opcion == 0){
                    bandera = false;
                }

            }
            catch(Exception e){
                System.out.println("Haz ingresado una opción incorrecta");}
        }
    }
}
