package Vistas;

import Modelos.Aerolinea;
import Modelos.Aeronave;
import Modelos.Agencia;
import Modelos.Carro;
import Modelos.Hotel;
import Modelos.Itinerario;
import Modelos.Trayecto;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaTrayecto {
    private Agencia agencia;

    public VistaTrayecto(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nTRAYECTOS");
                System.out.println("1 - Listar Trayectos");
                System.out.println("2 - Agregar Trayecto");
                System.out.println("3 - Buscar Trayecto");
                System.out.println("4 - Eliminar Trayecto");
                System.out.println("5 - Actualizar Trayecto");
                System.out.println("6 - Asociar Trayecto a Itinerario");
                System.out.println("7 - Asociar Aerolínea / Aeronave a Trayecto (Aéreo)");
                System.out.println("8 - Asociar Hotel / Carro a Trayecto (Terrestre)");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarTrayectos();
                } else if (opcion == 2) {
                    this.AgregarTrayecto(teclado);
                } else if (opcion == 3) {
                    this.BuscarTrayecto(teclado);
                } else if (opcion == 4) {
                    this.EliminarTrayecto(teclado);
                } else if (opcion == 5) {
                    this.ActualizarTrayecto(teclado);
                } else if (opcion == 6) {
                    this.asociarTrayectoItinerario(teclado);
                } else if (opcion == 7) {
                    this.asociarAereo(teclado);
                } else if (opcion == 8) {
                    this.asociarTerrestre(teclado);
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

    public void ListarTrayectos() {
        boolean hay = false;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Costo: $" + actual.getCosto() +
                    " | Tipo: " + actual.getTipo());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay trayectos registrados.");
        }
    }

    public void AgregarTrayecto(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un trayecto con ese ID.");
        } else {
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();
            System.out.print("Costo: ");
            double costo = teclado.nextDouble();
            teclado.nextLine();
            System.out.print("Tipo (Aereo / Terrestre): ");
            String tipo = teclado.nextLine();

            this.agencia.getMisTrayectos().add(new Trayecto(id, nombre, costo, tipo));
            System.out.println("Trayecto agregado con éxito.");
        }
    }

    public void BuscarTrayecto(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Costo: $" + actual.getCosto() +
                        " | Tipo: " + actual.getTipo());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un trayecto con ese ID.");
        }
    }

    public void EliminarTrayecto(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Trayecto aEliminar = null;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                aEliminar = actual;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisTrayectos().remove(aEliminar);
            System.out.println("Trayecto eliminado correctamente.");
        } else {
            System.out.println("No se encontró un trayecto con ese ID.");
        }
    }

    public void ActualizarTrayecto(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nuevo costo: ");
                actual.setCosto(teclado.nextDouble());
                teclado.nextLine();
                System.out.print("Nuevo tipo (Aereo / Terrestre): ");
                actual.setTipo(teclado.nextLine());
                System.out.println("Trayecto actualizado correctamente.");
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un trayecto con ese ID.");
        }
    }

    public void asociarTrayectoItinerario(Scanner teclado) {
        System.out.print("ID del Trayecto: ");
        int idTray = teclado.nextInt();
        teclado.nextLine();

        Trayecto trayEncontrado = null;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == idTray) {
                trayEncontrado = actual;
            }
        }

        System.out.print("ID del Itinerario: ");
        int idIt = teclado.nextInt();
        teclado.nextLine();

        Itinerario itEncontrado = null;
        for (Viaje v : this.agencia.getMisViajes()) {
            for (Itinerario it : v.getMisItinerarios()) {
                if (it.getId() == idIt) {
                    itEncontrado = it;
                }
            }
        }

        if (trayEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (itEncontrado == null) {
            System.out.println("Error: No existe un itinerario con el ID " + idIt);
        } else {
            if (!itEncontrado.getMisTrayectos().contains(trayEncontrado)) {
                itEncontrado.getMisTrayectos().add(trayEncontrado);
                System.out.println("Trayecto asociado al itinerario con éxito.");
            } else {
                System.out.println("Error: Este trayecto ya está asociado a ese itinerario.");
            }
        }
    }

    public void asociarAereo(Scanner teclado) {
        System.out.print("ID del Trayecto: ");
        int idTray = teclado.nextInt();
        teclado.nextLine();

        Trayecto trayEncontrado = null;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == idTray) {
                trayEncontrado = actual;
            }
        }

        if (trayEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayEncontrado.getTipo().equalsIgnoreCase("Aereo")) {
            System.out.println("Error: El trayecto debe ser de tipo Aereo.");
        } else {
            System.out.print("ID de la Aerolínea: ");
            int idAero = teclado.nextInt();
            teclado.nextLine();

            Aerolinea aeroEncontrada = null;
            for (Aerolinea a : this.agencia.getMisAerolineas()) {
                if (a.getId() == idAero) {
                    aeroEncontrada = a;
                }
            }

            if (aeroEncontrada == null) {
                System.out.println("Error: No existe una aerolínea con el ID " + idAero);
            } else {
                trayEncontrado.setAerolinea(aeroEncontrada);
                System.out.print("ID de la Aeronave: ");
                int idAeronave = teclado.nextInt();
                teclado.nextLine();

                Aeronave aeronaveEncontrada = null;
                for (Aeronave av : aeroEncontrada.getMisAeronaves()) {
                    if (av.getId() == idAeronave) {
                        aeronaveEncontrada = av;
                    }
                }

                if (aeronaveEncontrada != null) {
                    trayEncontrado.setAeronave(aeronaveEncontrada);
                    System.out.println("Aerolínea y Aeronave asociadas al trayecto con éxito.");
                } else {
                    System.out.println("Aerolínea asociada. No se encontró una aeronave con ID " + idAeronave + " en esa aerolínea.");
                }
            }
        }
    }

    public void asociarTerrestre(Scanner teclado) {
        System.out.print("ID del Trayecto: ");
        int idTray = teclado.nextInt();
        teclado.nextLine();

        Trayecto trayEncontrado = null;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == idTray) {
                trayEncontrado = actual;
            }
        }

        if (trayEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayEncontrado.getTipo().equalsIgnoreCase("Terrestre")) {
            System.out.println("Error: El trayecto debe ser de tipo Terrestre.");
        } else {
            System.out.print("ID del Hotel: ");
            int idHotel = teclado.nextInt();
            teclado.nextLine();

            Hotel hotelEncontrado = null;
            for (Hotel h : this.agencia.getMisHoteles()) {
                if (h.getId() == idHotel) {
                    hotelEncontrado = h;
                }
            }

            if (hotelEncontrado == null) {
                System.out.println("Error: No existe un hotel con el ID " + idHotel);
            } else {
                trayEncontrado.setHotel(hotelEncontrado);
                System.out.print("ID del Carro: ");
                int idCarro = teclado.nextInt();
                teclado.nextLine();

                Carro carroEncontrado = null;
                for (Carro c : hotelEncontrado.getMisCarros()) {
                    if (c.getId() == idCarro) {
                        carroEncontrado = c;
                    }
                }

                if (carroEncontrado != null) {
                    trayEncontrado.setCarro(carroEncontrado);
                    System.out.println("Hotel y Carro asociados al trayecto con éxito.");
                } else {
                    System.out.println("Hotel asociado. No se encontró un carro con ID " + idCarro + " en ese hotel.");
                }
            }
        }
    }
}