package Vistas;

import Modelos.Agencia;
import Modelos.Municipio;

import java.util.Scanner;

public class VistaMunicipio {
    Agencia agencia;
    public VistaMunicipio(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try {
                System.out.println("MUNICIPIOS");
                System.out.println("1 - Listar Municipios");
                System.out.println("2 - Agregar Municipio");
                System.out.println("3 - Buscar Municipio");
                System.out.println("4 - Eliminar Municipio");
                System.out.println("5 - Actualizar Municipio");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarMunicipios();
                } else if (opcion == 2) {
                    this.AgregarMunicipio(teclado);
                } else if (opcion == 3) {
                    this.BuscarMunicipio(teclado);
                } else if (opcion == 4) {
                    this.EliminarMunicipio(teclado);
                } else if (opcion == 5) {
                    this.ActualizarMunicipio(teclado);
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

    public void ListarMunicipios() {
        boolean hay = false;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            System.out.println("ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                    " | Habitantes: " + actual.getCantidadHabitantes() + " | Municipio: " + actual.getMunicipio());
            hay = true;
        }
        if (!hay) System.out.println("No hay municipios registrados.");
    }

    public void AgregarMunicipio(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                System.out.println("Error: Ya existe un municipio con ese ID.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Cantidad de habitantes: ");
        int cantidadHabitantes = teclado.nextInt();
        teclado.nextLine();
        System.out.print("Municipio/Departamento: ");
        String municipio = teclado.nextLine();

        this.agencia.getMisMunicipios().add(new Municipio(id, nombre, cantidadHabitantes, municipio));
        System.out.println("Municipio agregado con éxito.");
    }

    public void BuscarMunicipio(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() + " | Nombre: " + actual.getNombre() +
                        " | Habitantes: " + actual.getCantidadHabitantes() + " | Municipio: " + actual.getMunicipio());
                return;
            }
        }
        System.out.println("No se encontró un municipio con ese ID.");
    }

    public void EliminarMunicipio(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Municipio aEliminar = null;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                aEliminar = actual;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisMunicipios().remove(aEliminar);
            System.out.println("Municipio eliminado correctamente.");
        } else {
            System.out.println("No se encontró un municipio con ese ID.");
        }
    }

    public void ActualizarMunicipio(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nueva cantidad de habitantes: ");
                actual.setCantidadHabitantes(teclado.nextInt());
                teclado.nextLine();
                System.out.print("Nuevo municipio/departamento: ");
                actual.setMunicipio(teclado.nextLine());
                System.out.println("Municipio actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un municipio con ese ID.");
    }
}