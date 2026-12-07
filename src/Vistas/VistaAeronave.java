package Vistas;

import Modelos.Aerolinea;
import Modelos.Aeronave;
import Modelos.Agencia;

import java.util.Scanner;

public class VistaAeronave {
    Agencia agencia;
    public VistaAeronave(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try {
                System.out.println("AERONAVES");
                System.out.println("1 - Listar Aeronaves");
                System.out.println("2 - Agregar Aeronave");
                System.out.println("3 - Buscar Aeronave");
                System.out.println("4 - Eliminar Aeronave");
                System.out.println("5 - Actualizar Aeronave");
                System.out.println("6 - Asignar Aeronave a Aerolinea");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();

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
                } else if(opcion == 6){
                    this.asignarAeronaveAAerolinea(teclado);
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
        if (!hay) System.out.println("No hay aeronaves registradas.");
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
            return;
        }

        System.out.print("ID de la aeronave: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Aerolinea a : this.agencia.getMisAerolineas()) {
            for (Aeronave av : a.getMisAeronaves()) {
                if (av.getId() == id) {
                    System.out.println("Error: Ya existe una aeronave con ese ID.");
                    return;
                }
            }
        }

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

    public void BuscarAeronave(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == id) {
                    System.out.println("Encontrado -> ID: " + actual.getId() + " | Marca: " + actual.getMarca() +
                            " | Modelo: " + actual.getModelo() + " | Aerolínea: " + aero.getNombre());
                    return;
                }
            }
        }
        System.out.println("No se encontró una aeronave con ese ID.");
    }

    public void EliminarAeronave(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Aerolinea aero : this.agencia.getMisAerolineas()) {
            Aeronave aEliminar = null;
            for (Aeronave actual : aero.getMisAeronaves()) {
                if (actual.getId() == id) {
                    aEliminar = actual;
                }
            }
            if (aEliminar != null) {
                aero.getMisAeronaves().remove(aEliminar);
                System.out.println("Aeronave eliminada correctamente.");
                return;
            }
        }
        System.out.println("No se encontró una aeronave con ese ID.");
    }

    public void ActualizarAeronave(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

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
                    return;
                }
            }
        }
        System.out.println("No se encontró una aeronave con ese ID.");
    }
    public void asignarAeronaveAAerolinea(Scanner teclado) {
        System.out.print("ID de la Aerolínea: ");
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
        for (Aeronave actual : this.agencia.getMisAeronaves()) {
            if (actual.getId() == idAeronave) {
                aeronaveEncontrada = actual;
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
}