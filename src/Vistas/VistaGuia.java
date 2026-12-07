package Vistas;

import Modelos.ActividadTuristica;
import Modelos.Agencia;
import Modelos.Guia;
import Modelos.GuiaActividad;
import Modelos.Usuario;
import java.util.Scanner;

public class VistaGuia {
    private Agencia agencia;

    public VistaGuia(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nGUÍAS");
                System.out.println("1 - Listar Guías");
                System.out.println("2 - Agregar Guía");
                System.out.println("3 - Buscar Guía");
                System.out.println("4 - Eliminar Guía");
                System.out.println("5 - Actualizar Guía");
                System.out.println("6 - Asociar Guía a Actividad Turística");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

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
                    this.asociarGuiaActividad(teclado);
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
                        " | Especialidad: " + g.getEspecialidad() +
                        " | Actividades asignadas: " + g.getMisGuiaActividad().size());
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

        boolean existe = false;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un usuario con ese ID.");
        } else {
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
    }

    public void BuscarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == id) {
                Guia g = (Guia) actual;
                System.out.println("Encontrado -> ID: " + g.getId() +
                        " | Nombre: " + g.getNombre() +
                        " | Edad: " + g.getEdad() +
                        " | Teléfono: " + g.getTelefono() +
                        " | Correo: " + g.getCorreo() +
                        " | Especialidad: " + g.getEspecialidad() +
                        " | Actividades asignadas: " + g.getMisGuiaActividad().size());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un guía con ese ID.");
        }
    }

    public void EliminarGuias(Scanner teclado) {
        System.out.print("Ingrese el ID del guía a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Usuario aEliminar = null;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == id) {
                aEliminar = actual;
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

        boolean actualizado = false;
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
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un guía con ese ID.");
        }
    }

    public void asociarGuiaActividad(Scanner teclado) {
        System.out.print("ID del Guía: ");
        int idGuia = teclado.nextInt();
        teclado.nextLine();

        Guia guiaEncontrado = null;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Guia && actual.getId() == idGuia) {
                guiaEncontrado = (Guia) actual;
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

        if (guiaEncontrado == null) {
            System.out.println("Error: No existe un guía con el ID " + idGuia);
        } else if (actEncontrada == null) {
            System.out.println("Error: No existe una actividad turística con el ID " + idAct);
        } else {
            System.out.print("ID de la asociación GuiaActividad: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre de la asociación: ");
            String nombre = teclado.nextLine();

            GuiaActividad ga = new GuiaActividad(idAsoc, nombre);
            ga.setGuia(guiaEncontrado);
            ga.setActividadTuristica(actEncontrada);
            guiaEncontrado.getMisGuiaActividad().add(ga);
            actEncontrada.getMisGuiaActividad().add(ga);
            System.out.println("Guía asociado a la actividad turística con éxito.");
        }
    }
}