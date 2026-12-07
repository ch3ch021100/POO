package Vistas;

import Modelos.Aerolinea;
import Modelos.Agencia;
import Modelos.Itinerario;
import Modelos.Trayecto;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaAerolinea {
    private Agencia agencia;

    public VistaAerolinea(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nAEROLÍNEAS");
                System.out.println("1 - Listar Aerolíneas");
                System.out.println("2 - Agregar Aerolínea");
                System.out.println("3 - Buscar Aerolínea");
                System.out.println("4 - Eliminar Aerolínea");
                System.out.println("5 - Actualizar Aerolínea");
                System.out.println("6 - Aeronaves");
                System.out.println("7 - Asociar Aerolínea a Trayecto");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.listarAerolineas();
                } else if (opcion == 2) {
                    this.agregarAerolinea(teclado);
                } else if (opcion == 3) {
                    this.buscarAerolinea(teclado);
                } else if (opcion == 4) {
                    this.eliminarAerolinea(teclado);
                } else if (opcion == 5) {
                    this.actualizarAerolinea(teclado);
                } else if (opcion == 6) {
                    VistaAeronave vistaAeronave = new VistaAeronave(agencia);
                    vistaAeronave.menu();
                } else if (opcion == 7) {
                    this.asociarAerolineaTrayecto(teclado);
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

    public void listarAerolineas() {
        boolean hay = false;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Aeronaves: " + actual.getMisAeronaves().size());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay aerolíneas registradas.");
        }
    }

    public void agregarAerolinea(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe una aerolínea con ese ID.");
        } else {
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            this.agencia.getMisAerolineas().add(new Aerolinea(id, nombre));
            System.out.println("Aerolínea agregada con éxito.");
        }
    }

    public void buscarAerolinea(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Aeronaves: " + actual.getMisAeronaves().size());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró una aerolínea con ese ID.");
        }
    }

    public void eliminarAerolinea(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aEliminar = null;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == id) {
                aEliminar = actual;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisAerolineas().remove(aEliminar);
            System.out.println("Aerolínea eliminada correctamente.");
        } else {
            System.out.println("No se encontró una aerolínea con ese ID.");
        }
    }

    public void actualizarAerolinea(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.println("Aerolínea actualizada correctamente.");
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró una aerolínea con ese ID.");
        }
    }

    public void asociarAerolineaTrayecto(Scanner teclado) {
        System.out.print("ID de la Aerolínea: ");
        int idAero = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aeroEncontrada = null;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == idAero) {
                aeroEncontrada = actual;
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

        if (aeroEncontrada == null) {
            System.out.println("Error: No existe una aerolínea con el ID " + idAero);
        } else if (trayectoEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayectoEncontrado.getTipo().equalsIgnoreCase("Aereo")) {
            System.out.println("Error: El trayecto debe ser de tipo Aereo.");
        } else {
            trayectoEncontrado.setAerolinea(aeroEncontrada);
            System.out.println("Aerolínea asociada al trayecto con éxito.");
        }
    }
}