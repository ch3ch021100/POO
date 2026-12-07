package Vistas;

import Modelos.Agencia;
import Modelos.Hotel;
import Modelos.Itinerario;
import Modelos.Trayecto;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaHotel {
    private Agencia agencia;

    public VistaHotel(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nHOTELES");
                System.out.println("1 - Listar Hoteles");
                System.out.println("2 - Agregar Hotel");
                System.out.println("3 - Buscar Hotel");
                System.out.println("4 - Eliminar Hotel");
                System.out.println("5 - Actualizar Hotel");
                System.out.println("6 - Habitaciones");
                System.out.println("7 - Carros");
                System.out.println("8 - Asociar Hotel a Trayecto");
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
                } else if (opcion == 6) {
                    VistaHabitacion vistaHabitacion = new VistaHabitacion(this.agencia);
                    vistaHabitacion.menu();
                } else if (opcion == 7) {
                    VistaCarro vistaCarro = new VistaCarro(this.agencia);
                    vistaCarro.menu();
                } else if (opcion == 8) {
                    this.asociarHotelTrayecto(teclado);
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

    public void ListarHoteles() {
        boolean hay = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Estrellas: " + actual.getEstrellas() +
                    " | Ubicación: " + actual.getUbicacion() +
                    " | Habitaciones: " + actual.getMisHabitaciones().size() +
                    " | Carros: " + actual.getMisCarros().size());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay hoteles registrados.");
        }
    }

    public void AgregarHotel(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un hotel con ese ID.");
        } else {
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
    }

    public void BuscarHotel(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Estrellas: " + actual.getEstrellas() +
                        " | Ubicación: " + actual.getUbicacion() +
                        " | Habitaciones: " + actual.getMisHabitaciones().size() +
                        " | Carros: " + actual.getMisCarros().size());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un hotel con ese ID.");
        }
    }

    public void EliminarHotel(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Hotel aEliminar = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == id) {
                aEliminar = actual;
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

        boolean actualizado = false;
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
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un hotel con ese ID.");
        }
    }

    public void asociarHotelTrayecto(Scanner teclado) {
        System.out.print("ID del Hotel: ");
        int idHotel = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelEncontrado = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == idHotel) {
                hotelEncontrado = actual;
            }
        }

        System.out.print("ID del Trayecto: ");
        int idTray = teclado.nextInt();
        teclado.nextLine();

        Trayecto trayectoEncontrado = null;
        for (Viaje v : this.agencia.getMisViajes()) {
            for (Itinerario it : v.getMisItinerarios()) {
                for (Trayecto tr : it.getMisTrayectos()) {
                    if (tr.getId() == idTray) {
                        trayectoEncontrado = tr;
                    }
                }
            }
        }

        if (hotelEncontrado == null) {
            System.out.println("Error: No existe un hotel con el ID " + idHotel);
        } else if (trayectoEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayectoEncontrado.getTipo().equalsIgnoreCase("Terrestre")) {
            System.out.println("Error: El trayecto debe ser de tipo Terrestre.");
        } else {
            trayectoEncontrado.setHotel(hotelEncontrado);
            System.out.println("Hotel asociado al trayecto con éxito.");
        }
    }
}