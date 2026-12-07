package Vistas;

import Modelos.ActividadTuristica;
import Modelos.Agencia;
import Modelos.Municipio;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaMunicipio {
    private Agencia agencia;

    public VistaMunicipio(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nMUNICIPIOS");
                System.out.println("1 - Listar Municipios");
                System.out.println("2 - Agregar Municipio");
                System.out.println("3 - Buscar Municipio");
                System.out.println("4 - Eliminar Municipio");
                System.out.println("5 - Actualizar Municipio");
                System.out.println("6 - Asociar Municipio a Actividad Turística");
                System.out.println("7 - Asignar Municipio a Viaje (Origen / Destino)");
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
                } else if (opcion == 6) {
                    this.asociarMunicipioActividad(teclado);
                } else if (opcion == 7) {
                    this.asignarMunicipioViaje(teclado);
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
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Habitantes: " + actual.getCantidadHabitantes() +
                    " | Municipio/Depto: " + actual.getMunicipio());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay municipios registrados.");
        }
    }

    public void AgregarMunicipio(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un municipio con ese ID.");
        } else {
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
    }

    public void BuscarMunicipio(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Habitantes: " + actual.getCantidadHabitantes() +
                        " | Municipio/Depto: " + actual.getMunicipio());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un municipio con ese ID.");
        }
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

        boolean actualizado = false;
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
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un municipio con ese ID.");
        }
    }

    public void asociarMunicipioActividad(Scanner teclado) {
        System.out.print("ID del Municipio: ");
        int idMun = teclado.nextInt();
        teclado.nextLine();

        Municipio munEncontrado = null;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == idMun) {
                munEncontrado = actual;
            }
        }

        System.out.print("ID de la Actividad Turística: ");
        int idAct = teclado.nextInt();
        teclado.nextLine();

        ActividadTuristica actEncontrada = null;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == idAct) {
                actEncontrada = actual;
            }
        }

        if (munEncontrado == null) {
            System.out.println("Error: No existe un municipio con el ID " + idMun);
        } else if (actEncontrada == null) {
            System.out.println("Error: No existe una actividad turística con el ID " + idAct);
        } else {
            actEncontrada.setMunicipio(munEncontrado);
            System.out.println("Municipio asociado a la actividad turística con éxito.");
        }
    }

    public void asignarMunicipioViaje(Scanner teclado) {
        System.out.print("ID del Municipio: ");
        int idMun = teclado.nextInt();
        teclado.nextLine();

        Municipio munEncontrado = null;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == idMun) {
                munEncontrado = actual;
            }
        }

        System.out.print("ID del Viaje: ");
        int idViaje = teclado.nextInt();
        teclado.nextLine();

        Viaje viajeEncontrado = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == idViaje) {
                viajeEncontrado = actual;
            }
        }

        if (munEncontrado == null) {
            System.out.println("Error: No existe un municipio con el ID " + idMun);
        } else if (viajeEncontrado == null) {
            System.out.println("Error: No existe un viaje con el ID " + idViaje);
        } else {
            System.out.println("¿Cómo desea asignar el municipio?");
            System.out.println("1 - Origen del Viaje");
            System.out.println("2 - Destino del Viaje");
            System.out.print("Opción: ");
            int tipo = teclado.nextInt();
            teclado.nextLine();

            if (tipo == 1) {
                viajeEncontrado.setOrigen(munEncontrado);
                System.out.println("Municipio asignado como origen del viaje con éxito.");
            } else if (tipo == 2) {
                viajeEncontrado.setDestino(munEncontrado);
                System.out.println("Municipio asignado como destino del viaje con éxito.");
            } else {
                System.out.println("Opción no válida.");
            }
        }
    }
}