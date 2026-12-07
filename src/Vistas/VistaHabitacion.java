package Vistas;

import Modelos.Agencia;
import Modelos.Habitacion;
import Modelos.Hotel;
import Modelos.Itinerario;
import Modelos.ItinerarioHabitacion;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaHabitacion {
    private Agencia agencia;

    public VistaHabitacion(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nHABITACIONES");
                System.out.println("1 - Listar Habitaciones");
                System.out.println("2 - Agregar Habitación");
                System.out.println("3 - Buscar Habitación");
                System.out.println("4 - Eliminar Habitación");
                System.out.println("5 - Actualizar Habitación");
                System.out.println("6 - Reservar Habitación a Itinerario");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.listarHabitaciones();
                } else if (opcion == 2) {
                    this.agregarHabitacion(teclado);
                } else if (opcion == 3) {
                    this.buscarHabitacion(teclado);
                } else if (opcion == 4) {
                    this.eliminarHabitacion(teclado);
                } else if (opcion == 5) {
                    this.actualizarHabitacion(teclado);
                } else if (opcion == 6) {
                    this.reservarHabitacionItinerario(teclado);
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.toString());
                teclado.nextLine();
            }
        }
    }

    public void listarHabitaciones() {
        boolean hay = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            for (Habitacion actual2 : actual.getMisHabitaciones()) {
                System.out.println("Hotel: " + actual.getNombre() +
                        " | ID: " + actual2.getId() +
                        " | Nombre: " + actual2.getNombre() +
                        " | Tipo: " + actual2.getTipo() +
                        " | Costo/Noche: $" + actual2.getCostoNoche() +
                        " | Reservas: " + actual2.getMisItinerarioHabitacion().size());
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay habitaciones registradas.");
        }
    }

    public void agregarHabitacion(Scanner teclado) {
        System.out.print("ID del Hotel al que pertenece: ");
        int idHotel = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelEncontrado = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            if (actual.getId() == idHotel) {
                hotelEncontrado = actual;
            }
        }

        if (hotelEncontrado == null) {
            System.out.println("Error: No existe un hotel con el ID " + idHotel);
        } else {
            System.out.print("ID de la Habitación: ");
            int idHab = teclado.nextInt();
            teclado.nextLine();

            boolean existe = false;
            for (Hotel actual : this.agencia.getMisHoteles()) {
                for (Habitacion actual2 : actual.getMisHabitaciones()) {
                    if (actual2.getId() == idHab) {
                        existe = true;
                    }
                }
            }

            if (existe) {
                System.out.println("Error: Ya existe una habitación con ese ID.");
            } else {
                System.out.print("Nombre: ");
                String nombre = teclado.nextLine();
                System.out.print("Tipo: ");
                String tipo = teclado.nextLine();
                System.out.print("Costo por noche: ");
                double costoNoche = teclado.nextDouble();
                teclado.nextLine();

                hotelEncontrado.getMisHabitaciones().add(new Habitacion(idHab, nombre, tipo, costoNoche));
                System.out.println("Habitación agregada con éxito al hotel " + hotelEncontrado.getNombre() + ".");
            }
        }
    }

    public void buscarHabitacion(Scanner teclado) {
        System.out.print("ID de la Habitación a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            for (Habitacion actual2 : actual.getMisHabitaciones()) {
                if (actual2.getId() == id) {
                    System.out.println("Encontrado -> Hotel: " + actual.getNombre() +
                            " | ID: " + actual2.getId() +
                            " | Nombre: " + actual2.getNombre() +
                            " | Tipo: " + actual2.getTipo() +
                            " | Costo/Noche: $" + actual2.getCostoNoche() +
                            " | Reservas: " + actual2.getMisItinerarioHabitacion().size());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró una habitación con ese ID.");
        }
    }

    public void eliminarHabitacion(Scanner teclado) {
        System.out.print("ID de la Habitación a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelContenedor = null;
        Habitacion aEliminar = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            for (Habitacion actual2 : actual.getMisHabitaciones()) {
                if (actual2.getId() == id) {
                    hotelContenedor = actual;
                    aEliminar = actual2;
                }
            }
        }

        if (aEliminar != null && hotelContenedor != null) {
            hotelContenedor.getMisHabitaciones().remove(aEliminar);
            System.out.println("Habitación eliminada correctamente.");
        } else {
            System.out.println("No se encontró una habitación con ese ID.");
        }
    }

    public void actualizarHabitacion(Scanner teclado) {
        System.out.print("ID de la Habitación a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            for (Habitacion actual2 : actual.getMisHabitaciones()) {
                if (actual2.getId() == id) {
                    System.out.print("Nuevo nombre: ");
                    actual2.setNombre(teclado.nextLine());
                    System.out.print("Nuevo tipo: ");
                    actual2.setTipo(teclado.nextLine());
                    System.out.print("Nuevo costo por noche: ");
                    actual2.setCostoNoche(teclado.nextDouble());
                    teclado.nextLine();
                    System.out.println("Habitación actualizada correctamente.");
                    actualizado = true;
                }
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró una habitación con ese ID.");
        }
    }

    public void reservarHabitacionItinerario(Scanner teclado) {
        System.out.print("ID del Itinerario: ");
        int idItinerario = teclado.nextInt();
        teclado.nextLine();

        Itinerario itEncontrado = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getId() == idItinerario) {
                    itEncontrado = actual2;
                }
            }
        }

        System.out.print("ID de la Habitación: ");
        int idHab = teclado.nextInt();
        teclado.nextLine();

        Habitacion habEncontrada = null;
        for (Hotel actual : this.agencia.getMisHoteles()) {
            for (Habitacion actual2 : actual.getMisHabitaciones()) {
                if (actual2.getId() == idHab) {
                    habEncontrada = actual2;
                }
            }
        }

        if (itEncontrado == null) {
            System.out.println("Error: No existe un itinerario con el ID " + idItinerario);
        } else if (habEncontrada == null) {
            System.out.println("Error: No existe una habitación con el ID " + idHab);
        } else {
            System.out.print("ID de la reserva (ItinerarioHabitacion): ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre de la reserva: ");
            String nombre = teclado.nextLine();

            ItinerarioHabitacion ih = new ItinerarioHabitacion(idAsoc, nombre);
            ih.setHabitacion(habEncontrada);
            ih.setItinerario(itEncontrado);
            itEncontrado.getMisItinerarioHabitacion().add(ih);
            habEncontrada.getMisItinerarioHabitacion().add(ih);
            System.out.println("Habitación reservada en el itinerario con éxito.");
        }
    }
}