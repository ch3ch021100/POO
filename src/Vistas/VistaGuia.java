package Vistas;

import Modelos.Agencia;
import Modelos.Guia;
import Modelos.Usuario;

import java.util.Scanner;

public class VistaGuia {
    Agencia agencia;
    public VistaGuia(Agencia agencia) {this.agencia=agencia;}
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try{
                System.out.println("GUIAS");
                System.out.println("1 - Listar Guias");
                System.out.println("2 - Agregar Guias");
                System.out.println("3 - Buscar Guias");
                System.out.println("4 - Eliminar Guias");
                System.out.println("5 - Actualizar Guias");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                if (opcion == 1) {
                    this.ListarGuias();
                } else if (opcion == 2) {
                    this.AgregarGuias(teclado);
                } else if (opcion == 3) {
                    this.BuscarGuias(teclado);
                } else if (opcion == 4) {
                    this.EliminarGuias(teclado);
                } else if (opcion == 5) {
                    this.ActualizarGuias(teclado);
                } else if (opcion == 6) {

                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }

            } catch (Exception e) {
                System.out.println("Has ingresado una opción incorrecta");
            }
        }
    }

    public void ListarGuias() {
        boolean hayGuias = false;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia) {
                Guia g = (Guia) actual;
                System.out.println("ID: " + g.getId() +
                        " | Nombre: " + g.getNombre() +
                        " | Edad: " + g.getEdad() +
                        " | Teléfono: " + g.getTelefono() +
                        " | Correo: " + g.getCorreo() +
                        " | Especialidad: " + g.getEspecialidad());
                hayGuias = true;
            }
        }
        if (!hayGuias) {
            System.out.println("No hay guías registrados.");
        }
    }

    public void AgregarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual.getId() == id) {
                System.out.println("Error: Ya existe un usuario con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Ingrese la edad: ");
        int edad = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Ingrese el teléfono: ");
        long telefono = teclado.nextLong();
        teclado.nextLine();
        System.out.print("Ingrese el correo: ");
        String correo = teclado.nextLine();
        System.out.print("Ingrese la especialidad: ");
        String especialidad = teclado.nextLine();

        Guia nuevoGuia = new Guia(id, nombre, edad, telefono, correo, especialidad);
        this.agencia.getMisUsuarios().add(nuevoGuia);
        System.out.println("Guía agregado con éxito.");
    }

    public void BuscarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == id) {
                Guia g = (Guia) actual;
                System.out.println("Encontrado -> ID: " + g.getId() +
                        " | Nombre: " + g.getNombre() +
                        " | Edad: " + g.getEdad() +
                        " | Teléfono: " + g.getTelefono() +
                        " | Correo: " + g.getCorreo() +
                        " | Especialidad: " + g.getEspecialidad());
                return;
            }
        }
        System.out.println("No se encontró un guía con ese ID.");
    }

    public void EliminarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Usuario aEliminar = null;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == id) {
                aEliminar = actual;
                break;
            }
        }

        if (aEliminar != null) {
            this.agencia.getMisUsuarios().remove(aEliminar);
            System.out.println("Guía eliminado correctamente.");
        } else {
            System.out.println("No se encontró un guía con ese ID.");
        }
    }

    public void ActualizarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == id) {
                Guia g = (Guia) actual;
                System.out.print("Ingrese el nuevo nombre: ");
                g.setNombre(teclado.nextLine());
                System.out.print("Ingrese la nueva edad: ");
                g.setEdad(teclado.nextInt());
                teclado.nextLine();
                System.out.print("Ingrese el nuevo teléfono: ");
                g.setTelefono(teclado.nextLong());
                teclado.nextLine();
                System.out.print("Ingrese el nuevo correo: ");
                g.setCorreo(teclado.nextLine());
                System.out.print("Ingrese la nueva especialidad: ");
                g.setEspecialidad(teclado.nextLine());

                System.out.println("Guía actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un guía con ese ID.");
    }

}
