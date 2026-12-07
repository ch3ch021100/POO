package Vistas;

import Modelos.Agencia;
import Modelos.Hotel;

import java.util.Scanner;

public class VistaHotel {
    Agencia agencia;
    public VistaHotel(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try {
                System.out.println("HOTELES");
                System.out.println("1 - Listar Hoteles");
                System.out.println("2 - Agregar Hotel");
                System.out.println("3 - Buscar Hotel");
                System.out.println("4 - Eliminar Hotel");
                System.out.println("5 - Actualizar Hotel");
                System.out.println("6 - Habitaciones");
                System.out.println("7 - Carros");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarHoteles();
                } else if (opcion == 2) {
                    this.AgregarHotel(teclado);
                } else if (opcion == 3) {
                    this.BuscarHotel(teclado);
                } else if (opcion == 4) {
                    this.EliminarHotel(teclado);
                } else if (opcion == 5) {
                    this.ActualizarHotel(teclado);
                }else if (opcion == 6) {
                    VistaHabitacion vistaHabitacion = new VistaHabitacion(agencia);
                    vistaHabitacion.menu();
                    }
                else if (opcion == 7) {
                    VistaCarro vistaCarro = new VistaCarro(agencia);
                    vistaCarro.menu();
                }
                 else if (opcion == 0) {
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

    public void ListarHoteles() {
        boolean hay = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            System.out.println("ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                    " | Estrellas: " + actual.getEstrellas() + " | Ubicación: " + actual.getUbicacion());
            hay = true;
        }
        if (!hay) System.out.println("No hay hoteles registrados.");
    }

    public void AgregarHotel(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                System.out.println("Error: Ya existe un hotel con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Estrellas: ");
        int estrellas = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Ubicación: ");
        String ubicacion = teclado.nextLine();

        this.agencia.getMisHoteles().add(new Hotel(id, nombre, estrellas, ubicacion));
        System.out.println("Hotel agregado con éxito.");
    }

    public void BuscarHotel(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                        " | Estrellas: " + actual.getEstrellas() + " | Ubicación: " + actual.getUbicacion());
                return;
            }
        }
        System.out.println("No se encontró un hotel con ese ID.");
    }

    public void EliminarHotel(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Hotel aEliminar = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                aEliminar = actual;
                break;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisHoteles().remove(aEliminar);
            System.out.println("Hotel eliminado correctamente.");
        } else {
            System.out.println("No se encontró un hotel con ese ID.");
        }
    }

    public void ActualizarHotel(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nuevas estrellas: ");
                actual.setEstrellas(teclado.nextInt());
                teclado.nextLine();
                System.out.print("Nueva ubicación: ");
                actual.setUbicacion(teclado.nextLine());
                System.out.println("Hotel actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un hotel con ese ID.");
    }
}