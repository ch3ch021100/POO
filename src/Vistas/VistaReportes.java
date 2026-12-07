package Vistas;

import Modelos.Agencia;
import Modelos.Hotel;
import Modelos.Plan;

import java.util.Scanner;

public class VistaReportes {
    Agencia agencia;

    public VistaReportes(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("REPORTES DE LA AGENCIA");
                System.out.println("1  - Promedio de actividades por plan (viajes aéreos y terrestres)");
                System.out.println("2  - Mínimo costo de trayecto aéreo por aerolínea");
                System.out.println("3  - Cantidad de viajes con actividad específica y vehículo del hotel con menos habitaciones");
                System.out.println("4  - Suma total de costos de vuelos para un cliente específico");
                System.out.println("5  - Hoteles con habitaciones reservadas en viajes con plan de al menos 3 actividades");
                System.out.println("6  - Promedio de trayectos por viaje para clientes con más de un viaje");
                System.out.println("7  - Máximo número de actividades en un plan (viajes con trayecto terrestre)");
                System.out.println("8  - Conteo de clientes por aerolínea y actividad en municipio específico");
                System.out.println("9  - Suma total de costos de transporte para un viaje específico");
                System.out.println("10 - Planes con actividad específica contratados por clientes con más de un viaje");
                System.out.println("11 - Promedio de habitaciones reservadas por hotel (viajes aéreos y terrestres)");
                System.out.println("12 - Cantidad de carros diferentes del cliente con más viajes");
                System.out.println("0  - Volver");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    System.out.println("Promedio de actividades por plan: " + this.agencia.reporte1PromedioActividadesPorPlan());
                } else if (opcion == 2) {
                    System.out.print("Ingrese el ID de la aerolínea: ");
                    int idAerolinea = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Mínimo costo de trayecto aéreo: $" + this.agencia.reporte2MinimoCostoAereoPorAerolinea(idAerolinea));
                } else if (opcion == 3) {
                    System.out.print("Ingrese el ID de la actividad turística: ");
                    int idActividad = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Cantidad de viajes: " + this.agencia.reporte3ViajesActividadYHotelMenosHabitaciones(idActividad));
                } else if (opcion == 4) {
                    System.out.print("Ingrese el ID del cliente: ");
                    int idCliente = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Suma total de costos de vuelos: $" + this.agencia.reporte4SumaCostosVuelosCliente(idCliente));
                } else if (opcion == 5) {
                    java.util.LinkedList<Hotel> hoteles = this.agencia.reporte5HotelesEnViajesConPlan3Actividades();
                    if (hoteles.isEmpty()) {
                        System.out.println("No se encontraron hoteles que cumplan la condición.");
                    } else {
                        System.out.println("Hoteles encontrados:");
                        for (Hotel actual : hoteles) {
                            System.out.println("- ID: " + actual.getId() + " | Nombre: " + actual.getNombre());
                        }
                    }
                } else if (opcion == 6) {
                    System.out.println("Promedio de trayectos por viaje: " + this.agencia.reporte6PromedioTrayectosClientesMasDeUnViaje());
                } else if (opcion == 7) {
                    System.out.println("Máximo número de actividades en un plan: " + this.agencia.reporte7MaxActividadesPlanViajeTerrestre());
                } else if (opcion == 8) {
                    System.out.print("Ingrese el ID de la aerolínea: ");
                    int idAerolinea = teclado.nextInt();
                    teclado.nextLine();
                    System.out.print("Ingrese el ID de la actividad turística: ");
                    int idActividad = teclado.nextInt();
                    teclado.nextLine();
                    System.out.print("Ingrese el ID del municipio: ");
                    int idMunicipio = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Conteo de clientes: " + this.agencia.reporte8ConteoClientesAerolineaYActividadMunicipio(idAerolinea, idActividad, idMunicipio));
                } else if (opcion == 9) {
                    System.out.print("Ingrese el ID del viaje: ");
                    int idViaje = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Suma total de costos de transporte: $" + this.agencia.reporte9SumaCostosTransporteViaje(idViaje));
                } else if (opcion == 10) {
                    System.out.print("Ingrese el ID de la actividad turística: ");
                    int idActividad = teclado.nextInt();
                    teclado.nextLine();
                    java.util.LinkedList<Plan> planes = this.agencia.reporte10PlanesConActividadClientesFrecuentes(idActividad);
                    if (planes.isEmpty()) {
                        System.out.println("No se encontraron planes que cumplan la condición.");
                    } else {
                        System.out.println("Planes encontrados:");
                        for (Plan actual : planes) {
                            System.out.println("- ID: " + actual.getId() + " | Nombre: " + actual.getNombre());
                        }
                    }
                } else if (opcion == 11) {
                    System.out.println("Promedio de habitaciones reservadas por hotel: " + this.agencia.reporte11PromedioHabitacionesPorHotel());
                } else if (opcion == 12) {
                    System.out.println("Cantidad de carros diferentes del cliente con más viajes: " + this.agencia.reporte12CarrosDiferentesClienteMasViajes());
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Has ingresado una opción o dato incorrecto");
                teclado.nextLine();
            }
        }
    }
}