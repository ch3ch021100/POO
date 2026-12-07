package Vistas;

import Modelos.Agencia;
import Modelos.Carro;
import Modelos.Hotel;

import java.util.Scanner;

public class VistaCarro {
    Agencia agencia;
    public VistaCarro(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("CARROS");
                System.out.println("1 - Listar Carros");
                System.out.println("2 - Agregar Carros");
                System.out.println("3 - Buscar Carros");
                System.out.println("4 - Eliminar Carros");
                System.out.println("5 - Actualizar Carros");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();

                if (opcion == 1) {
                    this.ListarCarros();
                } else if (opcion == 2) {
                    this.AgregarCarros(teclado);
                } else if (opcion == 3) {
                    this.BuscarCarros(teclado);
                } else if (opcion == 4) {
                    this.EliminarCarros(teclado);
                } else if (opcion == 5) {
                    this.ActualizarCarros(teclado);
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }

            } catch (Exception e) {
                System.out.println("Has ingresado una opción incorrecta");
                teclado.nextLine(); // Limpiar el error del buffer
            }
        }
    }

    public void ListarCarros() {
        boolean hayCarros = false;
        for (Hotel hotel : this.agencia.getMisHoteles()) {
            for (Carro actual : hotel.getMisCarros()) {
                System.out.println("ID: " + actual.getId() +
                        " | Marca: " + actual.getMarca() +
                        " | Modelo: " + actual.getModelo() +
                        " | Color: " + actual.getColor() +
                        " | Pasajeros: " + actual.getPasajeros() +
                        " | Peso: " + actual.getPeso() +
                        " | Hotel: " + hotel.getNombre());
                hayCarros = true;
            }
        }
        if (!hayCarros) {
            System.out.println("No hay carros registrados.");
        }
    }

    public void AgregarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del hotel al que pertenece el carro: ");
        int idHotel = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelEncontrado = null;
        for (Hotel h : this.agencia.getMisHoteles()) {
            if (h.getId() == idHotel) {
                hotelEncontrado = h;
                break;
            }
        }

        if (hotelEncontrado == null) {
            System.out.println("Error: No se encontró un hotel con ese ID.");
            return;
        }

        System.out.print("Ingrese el ID del carro: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        // Validar que no exista un carro con ese ID en ningún hotel
        for (Hotel h : this.agencia.getMisHoteles()) {
            for (Carro c : h.getMisCarros()) {
                if (c.getId() == id) {
                    System.out.println("Error: Ya existe un carro con ese ID.");
                    return;
                }
            }
        }

        System.out.print("Ingrese la marca: ");
        String marca = teclado.nextLine();
        System.out.print("Ingrese el modelo: ");
        String modelo = teclado.nextLine();
        System.out.print("Ingrese el color: ");
        String color = teclado.nextLine();
        System.out.print("Ingrese la capacidad de pasajeros: ");
        int pasajeros = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Ingrese el peso: ");
        double peso = teclado.nextDouble();
        teclado.nextLine();

        Carro nuevoCarro = new Carro(id, marca, modelo, color, pasajeros, peso);
        hotelEncontrado.getMisCarros().add(nuevoCarro);
        System.out.println("Carro agregado con éxito al hotel " + hotelEncontrado.getNombre() + ".");
    }

    public void BuscarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel hotel : this.agencia.getMisHoteles()) {
            for (Carro actual : hotel.getMisCarros()) {
                if (actual.getId() == id) {
                    System.out.println("Encontrado -> ID: " + actual.getId() +
                            " | Marca: " + actual.getMarca() +
                            " | Modelo: " + actual.getModelo() +
                            " | Color: " + actual.getColor() +
                            " | Pasajeros: " + actual.getPasajeros() +
                            " | Peso: " + actual.getPeso() +
                            " | Hotel: " + hotel.getNombre());
                    return;
                }
            }
        }
        System.out.println("No se encontró un carro con ese ID.");
    }

    public void EliminarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel hotel : this.agencia.getMisHotels()) {
            Carro aEliminar = null;
            for (Carro actual : hotel.getMisCarros()) {
                if (actual.getId() == id) {
                    aEliminar = actual;
                }
            }
            if (aEliminar != null) {
                hotel.getMisCarros().remove(aEliminar);
                System.out.println("Carro eliminado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un carro con ese ID.");
    }

    public void ActualizarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Hotel hotel : this.agencia.getMisHotels()) {
            for (Carro actual : hotel.getMisCarros()) {
                if (actual.getId() == id) {
                    System.out.print("Ingrese la nueva marca: ");
                    actual.setMarca(teclado.nextLine());
                    System.out.print("Ingrese el nuevo modelo: ");
                    actual.setModelo(teclado.nextLine());
                    System.out.print("Ingrese el nuevo color: ");
                    actual.setColor(teclado.nextLine());
                    System.out.print("Ingrese la nueva capacidad de pasajeros: ");
                    actual.setPasajeros(teclado.nextInt());
                    teclado.nextLine();
                    System.out.print("Ingrese el nuevo peso: ");
                    actual.setPeso(teclado.nextDouble());
                    teclado.nextLine();

                    System.out.println("Carro actualizado correctamente.");
                    return;
                }
            }
        }
        System.out.println("No se encontró un carro con ese ID.");
    }
}