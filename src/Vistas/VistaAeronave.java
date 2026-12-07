package Vistas;

import Modelos.Aerolinea;
import Modelos.Aeronave;
import Modelos.Agencia;
import Modelos.Itinerario;
import Modelos.Trayecto;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaAeronave {
    private Agencia agencia;

    public VistaAeronave(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nAERONAVES");
                System.out.println("1 - Listar Aeronaves");
                System.out.println("2 - Agregar Aeronave");
                System.out.println("3 - Buscar Aeronave");
                System.out.println("4 - Eliminar Aeronave");
                System.out.println("5 - Actualizar Aeronave");
                System.out.println("6 - Asignar Aeronave a Aerolínea");
                System.out.println("7 - Asociar Aeronave a Trayecto");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarAeronaves();
                } else if (opcion == 2) {
                    this.AgregarAeronave(teclado);
                } else if (opcion == 3) {
                    this.BuscarAeronave(teclado);
                } else if (opcion == 4) {
                    this.EliminarAeronave(teclado);
                } else if (opcion == 5) {
                    this.ActualizarAeronave(teclado);
                } else if (opcion == 6) {
                    this.asignarAeronaveAAerolinea(teclado);
                } else if (opcion == 7) {
                    this.asociarAeronaveTrayecto(teclado);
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

    public void ListarAeronaves() {
        boolean hay = false;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                System.out.println("ID: " + actual.getId() + " | Marca: " + actual.getMarca() +
                        " | Modelo: " + actual.getModelo() + " | Color: " + actual.getColor() +
                        " | Pasajeros: " + actual.getPasajeros() + " | Peso: " + actual.getPeso() +
                        " | Aerolínea: " + aero.getNombre());
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay aeronaves registradas.");
        }
    }

    public void AgregarAeronave(Scanner teclado) {
        System.out.print("ID de la aerolínea dueña: ");
        int idAero = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aeroEncontrada = null;
        for (Aerolinea a : this.agencia.getMisAerolineas()) {
            if (a.getId() == idAero) {
                aeroEncontrada = a;
            }
        }

        if (aeroEncontrada == null) {
            System.out.println("Error: No se encontró una aerolínea con ese ID.");
        } else {
            System.out.print("ID de la aeronave: ");
            int id = teclado.nextInt();
            teclado.nextLine();

            boolean existe = false;
            for (Aerolinea a : this.agencia.getMisAerolineas()) {
                for (Aeronave av : a.getMisAeronaves()) {
                    if (av.getId() == id) {
                        existe = true;
                    }
                }
            }

            if (existe) {
                System.out.println("Error: Ya existe una aeronave con ese ID.");
            } else {
                System.out.print("Marca: ");
                String marca = teclado.nextLine();
                System.out.print("Modelo: ");
                String modelo = teclado.nextLine();
                System.out.print("Color: ");
                String color = teclado.nextLine();
                System.out.print("Pasajeros: ");
                int pasajeros = teclado.nextInt();
                teclado.nextLine();
                System.out.print("Peso: ");
                double peso = teclado.nextDouble();
                teclado.nextLine();

                aeroEncontrada.getMisAeronaves().add(new Aeronave(id, marca, modelo, color, pasajeros, peso));
                System.out.println("Aeronave agregada con éxito.");
            }
        }
    }

    public void BuscarAeronave(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == id) {
                    System.out.println("Encontrado -> ID: " + actual.getId() + " | Marca: " + actual.getMarca() +
                            " | Modelo: " + actual.getModelo() + " | Color: " + actual.getColor() +
                            " | Pasajeros: " + actual.getPasajeros() + " | Peso: " + actual.getPeso() +
                            " | Aerolínea: " + aero.getNombre());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró una aeronave con ese ID.");
        }
    }

    public void EliminarAeronave(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aeroContenedora = null;
        Aeronave aEliminar = null;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == id) {
                    aeroContenedora = aero;
                    aEliminar = actual;
                }
            }
        }

        if (aeroContenedora != null && aEliminar != null) {
            aeroContenedora.getMisAeronaves().remove(aEliminar);
            System.out.println("Aeronave eliminada correctamente.");
        } else {
            System.out.println("No se encontró una aeronave con ese ID.");
        }
    }

    public void ActualizarAeronave(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == id) {
                    System.out.print("Nueva marca: ");
                    actual.setMarca(teclado.nextLine());
                    System.out.print("Nuevo modelo: ");
                    actual.setModelo(teclado.nextLine());
                    System.out.print("Nuevo color: ");
                    actual.setColor(teclado.nextLine());
                    System.out.print("Nuevos pasajeros: ");
                    actual.setPasajeros(teclado.nextInt());
                    teclado.nextLine();
                    System.out.print("Nuevo peso: ");
                    actual.setPeso(teclado.nextDouble());
                    teclado.nextLine();
                    System.out.println("Aeronave actualizada correctamente.");
                    actualizado = true;
                }
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró una aeronave con ese ID.");
        }
    }

    public void asignarAeronaveAAerolinea(Scanner teclado) {
        System.out.print("ID de la Aerolínea destino: ");
        int idAerolinea = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aerolineaEncontrada = null;
        for (Aerolinea actual : this.agencia.getMisAerolineas()) {
            if (actual.getId() == idAerolinea) {
                aerolineaEncontrada = actual;
            }
        }

        System.out.print("ID de la Aeronave: ");
        int idAeronave = teclado.nextInt();
        teclado.nextLine();

        Aeronave aeronaveEncontrada = null;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == idAeronave) {
                    aeronaveEncontrada = actual;
                }
            }
        }

        if (aerolineaEncontrada == null) {
            System.out.println("Error: No existe una aerolínea con el ID " + idAerolinea);
        } else if (aeronaveEncontrada == null) {
            System.out.println("Error: No existe una aeronave con el ID " + idAeronave);
        } else {
            if (!aerolineaEncontrada.getMisAeronaves().contains(aeronaveEncontrada)) {
                aerolineaEncontrada.getMisAeronaves().add(aeronaveEncontrada);
                System.out.println("Aeronave asignada a la aerolínea con éxito.");
            } else {
                System.out.println("Error: Esta aeronave ya está asignada a esa aerolínea.");
            }
        }
    }

    public void asociarAeronaveTrayecto(Scanner teclado) {
        System.out.print("ID de la Aeronave: ");
        int idAeronave = teclado.nextInt();
        teclado.nextLine();

        Aerolinea aeroDuena = null;
        Aeronave aeronaveEncontrada = null;
        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == idAeronave) {
                    aeroDuena = aero;
                    aeronaveEncontrada = actual;
                }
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

        if (aeronaveEncontrada == null) {
            System.out.println("Error: No existe una aeronave con el ID " + idAeronave);
        } else if (trayectoEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayectoEncontrado.getTipo().equalsIgnoreCase("Aereo")) {
            System.out.println("Error: El trayecto debe ser de tipo Aereo.");
        } else {
            trayectoEncontrado.setAeronave(aeronaveEncontrada);
            if (trayectoEncontrado.getAerolinea() == null && aeroDuena != null) {
                trayectoEncontrado.setAerolinea(aeroDuena);
            }
            System.out.println("Aeronave asociada al trayecto con éxito.");
        }
    }
}