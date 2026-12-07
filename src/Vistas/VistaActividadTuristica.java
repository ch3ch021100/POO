package Vistas;

import Modelos.ActividadPlan;
import Modelos.ActividadTuristica;
import Modelos.Agencia;
import Modelos.Guia;
import Modelos.GuiaActividad;
import Modelos.Municipio;
import Modelos.Plan;
import Modelos.Usuario;
import java.util.Scanner;

public class VistaActividadTuristica {
    private Agencia agencia;

    public VistaActividadTuristica(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("ACTIVIDADES TURÍSTICAS");
                System.out.println("1 - Listar Actividades");
                System.out.println("2 - Agregar Actividad");
                System.out.println("3 - Buscar Actividad");
                System.out.println("4 - Eliminar Actividad");
                System.out.println("5 - Actualizar Actividad");
                System.out.println("6 - Asignar Guía a Actividad");
                System.out.println("7 - Asignar Municipio a Actividad");
                System.out.println("8 - Asociar Actividad a Plan");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();

                if (opcion == 1) {
                    this.listarActividades();
                } else if (opcion == 2) {
                    this.agregarActividad(teclado);
                } else if (opcion == 3) {
                    this.buscarActividad(teclado);
                } else if (opcion == 4) {
                    this.eliminarActividad(teclado);
                } else if (opcion == 5) {
                    this.actualizarActividad(teclado);
                } else if (opcion == 6) {
                    this.asociarGuiaActividad(teclado);
                } else if (opcion == 7) {
                    this.asignarMunicipioActividad(teclado);
                } else if (opcion == 8) {
                    this.asociarActividadPlan(teclado);
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.toString());
                teclado.nextLine();
            }
        }
    }

    public void listarActividades() {
        if (this.agencia.getMisActividadesTuristicas().isEmpty()) {
            System.out.println("No hay actividades registradas.");
        } else {
            for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
                String nombreMun = "Sin asignar";
                if (actual.getMunicipio() != null) {
                    nombreMun = actual.getMunicipio().getNombre();
                }
                System.out.println("ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Precio: $" + actual.getPrecio() +
                        " | Municipio: " + nombreMun);
            }
        }
    }

    public void agregarActividad(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe una actividad turística con ese ID.");
        } else {
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();
            System.out.print("Precio: ");
            double precio = teclado.nextDouble();
            teclado.nextLine();

            this.agencia.getMisActividadesTuristicas().add(new ActividadTuristica(id, nombre, precio));
            System.out.println("Actividad turística agregada con éxito.");
        }
    }

    public void buscarActividad(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == id) {
                String nombreMun = "Sin asignar";
                if (actual.getMunicipio() != null) {
                    nombreMun = actual.getMunicipio().getNombre();
                }
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Precio: $" + actual.getPrecio() +
                        " | Municipio: " + nombreMun);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró una actividad turística con ese ID.");
        }
    }

    public void eliminarActividad(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        ActividadTuristica aEliminar = null;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == id) {
                aEliminar = actual;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisActividadesTuristicas().remove(aEliminar);
            System.out.println("Actividad turística eliminada correctamente.");
        } else {
            System.out.println("No se encontró una actividad turística con ese ID.");
        }
    }

    public void actualizarActividad(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nuevo precio: ");
                actual.setPrecio(teclado.nextDouble());
                teclado.nextLine();
                System.out.println("Actividad turística actualizada correctamente.");
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró una actividad turística con ese ID.");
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
            System.out.println("Guía asignado a la actividad con éxito.");
        }
    }

    public void asignarMunicipioActividad(Scanner teclado) {
        System.out.print("ID de la Actividad Turística: ");
        int idAct = teclado.nextInt();
        teclado.nextLine();
        ActividadTuristica actEncontrada = null;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == idAct) {
                actEncontrada = actual;
            }
        }

        System.out.print("ID del Municipio: ");
        int idMun = teclado.nextInt();
        teclado.nextLine();
        Municipio munEncontrado = null;
        for (Municipio actual : this.agencia.getMisMunicipios()) {
            if (actual.getId() == idMun) {
                munEncontrado = actual;
            }
        }

        if (actEncontrada == null) {
            System.out.println("Error: No existe una actividad turística con el ID " + idAct);
        } else if (munEncontrado == null) {
            System.out.println("Error: No existe un municipio con el ID " + idMun);
        } else {
            actEncontrada.setMunicipio(munEncontrado);
            System.out.println("Municipio asignado a la actividad con éxito.");
        }
    }

    public void asociarActividadPlan(Scanner teclado) {
        System.out.print("ID de la Actividad Turística: ");
        int idAct = teclado.nextInt();
        teclado.nextLine();
        ActividadTuristica actEncontrada = null;
        for (ActividadTuristica actual : this.agencia.getMisActividadesTuristicas()) {
            if (actual.getId() == idAct) {
                actEncontrada = actual;
            }
        }

        System.out.print("ID del Plan: ");
        int idPlan = teclado.nextInt();
        teclado.nextLine();
        Plan planEncontrado = null;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == idPlan) {
                planEncontrado = actual;
            }
        }

        if (actEncontrada == null) {
            System.out.println("Error: No existe una actividad turística con el ID " + idAct);
        } else if (planEncontrado == null) {
            System.out.println("Error: No existe un plan con el ID " + idPlan);
        } else {
            System.out.print("ID de la asociación ActividadPlan: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre de la asociación: ");
            String nombre = teclado.nextLine();

            ActividadPlan ap = new ActividadPlan(idAsoc, nombre);
            ap.setActividadTuristica(actEncontrada);
            ap.setPlan(planEncontrado);
            planEncontrado.getMisActividadPlan().add(ap);
            System.out.println("Actividad asociada al plan con éxito.");
        }
    }
}