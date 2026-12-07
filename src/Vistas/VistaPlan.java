package Vistas;

import Modelos.ActividadPlan;
import Modelos.ActividadTuristica;
import Modelos.Agencia;
import Modelos.Plan;
import Modelos.PlanViaje;
import Modelos.Viaje;
import java.util.Scanner;

public class VistaPlan {
    private Agencia agencia;

    public VistaPlan(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nPLANES");
                System.out.println("1 - Listar Planes");
                System.out.println("2 - Agregar Plan");
                System.out.println("3 - Buscar Plan");
                System.out.println("4 - Eliminar Plan");
                System.out.println("5 - Actualizar Plan");
                System.out.println("6 - Asociar Actividad a Plan");
                System.out.println("7 - Asociar Plan a Viaje");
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
                    this.asociarActividadPlan(teclado);
                } else if (opcion == 7) {
                    this.asociarPlanViaje(teclado);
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
            String esPersonalizado = "No";
            if (actual.isPersonalizado()) {
                esPersonalizado = "Sí";
            }
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Personalizado: " + esPersonalizado +
                    " | Actividades: " + actual.getMisActividadPlan().size() +
                    " | Viajes: " + actual.getMisPlanViaje().size());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay planes registrados.");
        }
    }

    public void AgregarPlan(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un plan con ese ID.");
        } else {
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();
            System.out.print("¿Es personalizado? (true/false): ");
            boolean personalizado = teclado.nextBoolean();
            teclado.nextLine();

            this.agencia.getMisPlanes().add(new Plan(nombre, id, personalizado));
            System.out.println("Plan agregado con éxito.");
        }
    }

    public void BuscarPlan(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                String esPersonalizado = "No";
                if (actual.isPersonalizado()) {
                    esPersonalizado = "Sí";
                }
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Personalizado: " + esPersonalizado +
                        " | Actividades: " + actual.getMisActividadPlan().size() +
                        " | Viajes: " + actual.getMisPlanViaje().size());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un plan con ese ID.");
        }
    }

    public void EliminarPlan(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Plan aEliminar = null;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                aEliminar = actual;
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

        boolean actualizado = false;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("¿Es personalizado? (true/false): ");
                actual.setPersonalizado(teclado.nextBoolean());
                teclado.nextLine();
                System.out.println("Plan actualizado correctamente.");
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un plan con ese ID.");
        }
    }

    public void asociarActividadPlan(Scanner teclado) {
        System.out.print("ID del Plan: ");
        int idPlan = teclado.nextInt();
        teclado.nextLine();

        Plan planEncontrado = null;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == idPlan) {
                planEncontrado = actual;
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

        if (planEncontrado == null) {
            System.out.println("Error: No existe un plan con el ID " + idPlan);
        } else if (actEncontrada == null) {
            System.out.println("Error: No existe una actividad turística con el ID " + idAct);
        } else {
            System.out.print("ID de la asociación ActividadPlan: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre de la asociación: ");
            String nombre = teclado.nextLine();

            ActividadPlan ap = new ActividadPlan(idAsoc, nombre);
            ap.setPlan(planEncontrado);
            ap.setActividadTuristica(actEncontrada);
            planEncontrado.getMisActividadPlan().add(ap);
            System.out.println("Actividad asociada al plan con éxito.");
        }
    }

    public void asociarPlanViaje(Scanner teclado) {
        System.out.print("ID del Plan: ");
        int idPlan = teclado.nextInt();
        teclado.nextLine();

        Plan planEncontrado = null;
        for (Plan actual : this.agencia.getMisPlanes()) {
            if (actual.getId() == idPlan) {
                planEncontrado = actual;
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

        if (planEncontrado == null) {
            System.out.println("Error: No existe un plan con el ID " + idPlan);
        } else if (viajeEncontrado == null) {
            System.out.println("Error: No existe un viaje con el ID " + idViaje);
        } else {
            System.out.print("Nombre de la asociación PlanViaje: ");
            String nombre = teclado.nextLine();
            System.out.print("ID de la asociación PlanViaje: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();

            PlanViaje pv = new PlanViaje(nombre, idAsoc);
            pv.setPlan(planEncontrado);
            pv.setViaje(viajeEncontrado);
            planEncontrado.getMisPlanViaje().add(pv);
            viajeEncontrado.getMisPlanViaje().add(pv);
            System.out.println("Plan asociado al viaje con éxito.");
        }
    }
}