package Vistas;

import Modelos.Agencia;
import Modelos.Trayecto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class VistaTrayecto {
    Agencia agencia;

    public VistaTrayecto(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("TRAYECTOS");
                System.out.println("1 - Listar Trayectos");
                System.out.println("2 - Agregar Trayecto");
                System.out.println("3 - Buscar Trayecto");
                System.out.println("4 - Eliminar Trayecto");
                System.out.println("5 - Actualizar Trayecto");
                System.out.println("6 - ");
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

    public void ListarTrayectos() {
        boolean hay = false;
        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Costo: $" + actual.getCosto());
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

        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                System.out.println("Error: Ya existe un trayecto con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Costo: ");
        double costo = teclado.nextDouble();
        teclado.nextLine();
        System.out.println("Tipo: ");
        String tipo = teclado.nextLine();

        this.agencia.getMisTrayectos().add(new Trayecto(id, nombre, costo, tipo));
        System.out.println("Trayecto agregado con éxito.");
    }

    public void BuscarTrayecto(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Costo: $" + actual.getCosto());
                return;
            }
        }
        System.out.println("No se encontró un trayecto con ese ID.");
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

        for (Trayecto actual : this.agencia.getMisTrayectos()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nuevo costo: ");
                actual.setCosto(teclado.nextDouble());
                teclado.nextLine();
                System.out.println("Trayecto actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un trayecto con ese ID.");
    }
}