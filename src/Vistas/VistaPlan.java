package Vistas;

import Modelos.Agencia;
import Modelos.Plan;

import java.util.Scanner;

public class VistaPlan {
    Agencia agencia;
    public VistaPlan(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try {
                System.out.println("PLANES");
                System.out.println("1 - Listar Planes");
                System.out.println("2 - Agregar Plan");
                System.out.println("3 - Buscar Plan");
                System.out.println("4 - Eliminar Plan");
                System.out.println("5 - Actualizar Plan");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarPlanes();
                } else if (opcion == 2) {
                    this.AgregarPlan(teclado);
                } else if (opcion == 3) {
                    this.BuscarPlan(teclado);
                } else if (opcion == 4) {
                    this.EliminarPlan(teclado);
                } else if (opcion == 5) {
                    this.ActualizarPlan(teclado);
                } else if (opcion == 6) {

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

    public void ListarPlanes() {
        boolean hay = false;
        for (Plan actual : this.agencia.getMisPlanes()) {
            System.out.println("ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                    " | Personalizado: " + (actual.isPersonalizado() ? "Sí" : "No"));
            hay = true;
        }
        if (!hay) System.out.println("No hay planes registrados.");
    }

    public void AgregarPlan(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                System.out.println("Error: Ya existe un plan con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("¿Es personalizado? (true/false): ");
        boolean personalizado = teclado.nextBoolean();
        teclado.nextLine();

        this.agencia.getMisPlanes().add(new Plan(nombre, id, personalizado));
        System.out.println("Plan agregado con éxito.");
    }

    public void BuscarPlan(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                        " | Personalizado: " + (actual.isPersonalizado() ? "Sí" : "No"));
                return;
            }
        }
        System.out.println("No se encontró un plan con ese ID.");
    }

    public void EliminarPlan(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Plan aEliminar = null;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                aEliminar = actual;
                break;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisPlanes().remove(aEliminar);
            System.out.println("Plan eliminado correctamente.");
        } else {
            System.out.println("No se encontró un plan con ese ID.");
        }
    }

    public void ActualizarPlan(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("¿Es personalizado? (true/false): ");
                actual.setPersonalizado(teclado.nextBoolean());
                teclado.nextLine();
                System.out.println("Plan actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un plan con ese ID.");
    }
}