package Vistas;

import Modelos.Agencia;
import Modelos.Itinerario;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaItinerario {
    private Agencia agencia;

    public VistaItinerario(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nITINERARIOS");
                System.out.println("1 - Listar Itinerarios");
                System.out.println("2 - Agregar Itinerario");
                System.out.println("3 - Buscar Itinerario");
                System.out.println("4 - Eliminar Itinerario");
                System.out.println("5 - Actualizar Itinerario");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.listarItinerarios();
                } else if (opcion == 2) {
                    this.agregarItinerario(teclado);
                } else if (opcion == 3) {
                    this.buscarItinerario(teclado);
                } else if (opcion == 4) {
                    this.eliminarItinerario(teclado);
                } else if (opcion == 5) {
                    this.actualizarItinerario(teclado);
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

    public void listarItinerarios() {
        boolean hay = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                System.out.println("Viaje ID: " + actual.getId() +
                        " | ID Itinerario: " + actual2.getId() +
                        " | Orden: " + actual2.getOrden());
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay itinerarios registrados.");
        }
    }

    public void agregarItinerario(Scanner teclado) {
        System.out.print("ID del Viaje al que pertenece: ");
        int idViaje = teclado.nextInt();
        teclado.nextLine();

        Viaje viajeEncontrado = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == idViaje) {
                viajeEncontrado = actual;
            }
        }

        if (viajeEncontrado == null) {
            System.out.println("Error: No existe un viaje con el ID " + idViaje);
        } else {
            System.out.print("ID del Itinerario: ");
            int idIt = teclado.nextInt();
            teclado.nextLine();

            boolean existe = false;
            for (Viaje actual : this.agencia.getMisViajes()) {
                for (Itinerario actual2 : actual.getMisItinerarios()) {
                    if (actual2.getId() == idIt) {
                        existe = true;
                    }
                }
            }

            if (existe) {
                System.out.println("Error: Ya existe un itinerario con ese ID.");
            } else {
                System.out.print("Orden: ");
                int orden = teclado.nextInt();
                teclado.nextLine();

                viajeEncontrado.getMisItinerarios().add(new Itinerario(idIt, orden));
                System.out.println("Itinerario agregado con éxito al viaje " + viajeEncontrado.getId() + ".");
            }
        }
    }

    public void buscarItinerario(Scanner teclado) {
        System.out.print("ID del Itinerario a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getId() == id) {
                    System.out.println("Encontrado -> Viaje ID: " + actual.getId() +
                            " | ID Itinerario: " + actual2.getId() +
                            " | Orden: " + actual2.getOrden());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un itinerario con ese ID.");
        }
    }

    public void eliminarItinerario(Scanner teclado) {
        System.out.print("ID del Itinerario a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Viaje viajeContenedor = null;
        Itinerario aEliminar = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getId() == id) {
                    viajeContenedor = actual;
                    aEliminar = actual2;
                }
            }
        }

        if (aEliminar != null && viajeContenedor != null) {
            viajeContenedor.getMisItinerarios().remove(aEliminar);
            System.out.println("Itinerario eliminado correctamente.");
        } else {
            System.out.println("No se encontró un itinerario con ese ID.");
        }
    }

    public void actualizarItinerario(Scanner teclado) {
        System.out.print("ID del Itinerario a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getId() == id) {
                    System.out.print("Nuevo orden: ");
                    actual2.setOrden(teclado.nextInt());
                    teclado.nextLine();
                    System.out.println("Itinerario actualizado correctamente.");
                    actualizado = true;
                }
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un itinerario con ese ID.");
        }
    }
}