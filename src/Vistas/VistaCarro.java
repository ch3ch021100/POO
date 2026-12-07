package Vistas;

import Modelos.Agencia;
import Modelos.Carro;
import Modelos.Hotel;
import Modelos.Itinerario;
import Modelos.Trayecto;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaCarro {
    private Agencia agencia;

    public VistaCarro(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nCARROS");
                System.out.println("1 - Listar Carros");
                System.out.println("2 - Agregar Carro");
                System.out.println("3 - Buscar Carro");
                System.out.println("4 - Eliminar Carro");
                System.out.println("5 - Actualizar Carro");
                System.out.println("6 - Asociar Carro a Trayecto");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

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
                } else if (opcion == 6) {
                    this.asociarCarroTrayecto(teclado);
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
            }
        }

        if (hotelEncontrado == null) {
            System.out.println("Error: No se encontró un hotel con ese ID.");
        } else {
            System.out.print("Ingrese el ID del carro: ");
            int id = teclado.nextInt();
            teclado.nextLine();

            boolean existe = false;
            for (Hotel h : this.agencia.getMisHoteles()) {
                for (Carro c : h.getMisCarros()) {
                    if (c.getId() == id) {
                        existe = true;
                    }
                }
            }

            if (existe) {
                System.out.println("Error: Ya existe un carro con ese ID.");
            } else {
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
        }
    }

    public void BuscarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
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
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un carro con ese ID.");
        }
    }

    public void EliminarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelContenedor = null;
        Carro aEliminar = null;
        for (Hotel hotel : this.agencia.getMisHoteles()) {
            for (Carro actual : hotel.getMisCarros()) {
                if (actual.getId() == id) {
                    hotelContenedor = hotel;
                    aEliminar = actual;
                }
            }
        }

        if (hotelContenedor != null && aEliminar != null) {
            hotelContenedor.getMisCarros().remove(aEliminar);
            System.out.println("Carro eliminado correctamente.");
        } else {
            System.out.println("No se encontró un carro con ese ID.");
        }
    }

    public void ActualizarCarros(Scanner teclado) {
        System.out.print("Ingrese el ID del carro a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Hotel hotel : this.agencia.getMisHoteles()) {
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
                    actualizado = true;
                }
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un carro con ese ID.");
        }
    }

    public void asociarCarroTrayecto(Scanner teclado) {
        System.out.print("ID del Carro: ");
        int idCarro = teclado.nextInt();
        teclado.nextLine();

        Hotel hotelDueno = null;
        Carro carroEncontrado = null;
        for (Hotel h : this.agencia.getMisHoteles()) {
            for (Carro c : h.getMisCarros()) {
                if (c.getId() == idCarro) {
                    hotelDueno = h;
                    carroEncontrado = c;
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

        if (carroEncontrado == null) {
            System.out.println("Error: No existe un carro con el ID " + idCarro);
        } else if (trayectoEncontrado == null) {
            System.out.println("Error: No existe un trayecto con el ID " + idTray);
        } else if (!trayectoEncontrado.getTipo().equalsIgnoreCase("Terrestre")) {
            System.out.println("Error: El trayecto debe ser de tipo Terrestre.");
        } else {
            trayectoEncontrado.setCarro(carroEncontrado);
            if (trayectoEncontrado.getHotel() == null && hotelDueno != null) {
                trayectoEncontrado.setHotel(hotelDueno);
            }
            System.out.println("Carro asociado al trayecto con éxito.");
        }
    }
}