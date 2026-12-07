package Vistas;

import Modelos.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class VistaViaje {
    private DateTimeFormatter formato;
    private Agencia agencia;

    public VistaViaje(Agencia agencia) {
        this.agencia = agencia;
        this.formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("\nVIAJES");
                System.out.println("1 - Listar Viajes");
                System.out.println("2 - Agregar Viaje");
                System.out.println("3 - Buscar Viaje");
                System.out.println("4 - Eliminar Viaje");
                System.out.println("5 - Actualizar Viaje");
                System.out.println("6 - Trayectos");
                System.out.println("7 - Asociar Cliente a Viaje");
                System.out.println("8 - Asociar Plan a Viaje");
                System.out.println("9 - Asociar Vehículo a Itinerario");
                System.out.println("10 - Itinerarios");
                System.out.println("11 - Asignar Origen / Destino a Viaje");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    this.ListarViajes();
                } else if (opcion == 2) {
                    this.AgregarViaje(teclado);
                } else if (opcion == 3) {
                    this.BuscarViaje(teclado);
                } else if (opcion == 4) {
                    this.EliminarViaje(teclado);
                } else if (opcion == 5) {
                    this.ActualizarViaje(teclado);
                } else if (opcion == 6) {
                    VistaTrayecto vistaTrayecto = new VistaTrayecto(this.agencia);
                    vistaTrayecto.menu();
                } else if (opcion == 7) {
                    this.asociarClienteViaje(teclado);
                } else if (opcion == 8) {
                    this.asociarPlanViaje(teclado);
                } else if (opcion == 9) {
                    this.asignarVehiculoAItinerario(teclado);
                } else if (opcion == 10) {
                    VistaItinerario vistaItinerario = new VistaItinerario(this.agencia);
                    vistaItinerario.menu();
                } else if (opcion == 11) {
                    this.asignarOrigenDestino(teclado);
                } else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Has ingresado una opción o fecha incorrecta (Formato: yyyy-MM-dd HH:mm)");
                teclado.nextLine();
            }
        }
    }

    public void ListarViajes() {
        boolean hay = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            System.out.println("ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Tipo: " + actual.getTipo() +
                    " | Inicio: " + actual.getFechaInicio().format(this.formato) +
                    " | Fin: " + actual.getFechaFin().format(this.formato) +
                    " | Clientes: " + actual.getMisViajeCliente().size() +
                    " | Planes: " + actual.getMisPlanViaje().size() +
                    " | Itinerarios: " + actual.getMisItinerarios().size());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay viajes registrados.");
        }
    }

    public void AgregarViaje(Scanner teclado) {
        System.out.print("ID: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean existe = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == id) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Error: Ya existe un viaje con ese ID.");
        } else {
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();
            System.out.print("Tipo (ej. Familiar, Individual): ");
            String tipo = teclado.nextLine();
            System.out.print("Fecha inicio (yyyy-MM-dd HH:mm): ");
            LocalDateTime fechaInicio = LocalDateTime.parse(teclado.nextLine(), this.formato);
            System.out.print("Fecha fin (yyyy-MM-dd HH:mm): ");
            LocalDateTime fechaFin = LocalDateTime.parse(teclado.nextLine(), this.formato);

            this.agencia.getMisViajes().add(new Viaje(id, nombre, tipo, fechaInicio, fechaFin));
            System.out.println("Viaje agregado con éxito.");
        }
    }

    public void BuscarViaje(Scanner teclado) {
        System.out.print("ID a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean encontrado = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Tipo: " + actual.getTipo() +
                        " | Inicio: " + actual.getFechaInicio().format(this.formato) +
                        " | Fin: " + actual.getFechaFin().format(this.formato));
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró un viaje con ese ID.");
        }
    }

    public void EliminarViaje(Scanner teclado) {
        System.out.print("ID a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Viaje aEliminar = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == id) {
                aEliminar = actual;
            }
        }
        if (aEliminar != null) {
            this.agencia.getMisViajes().remove(aEliminar);
            System.out.println("Viaje eliminado correctamente.");
        } else {
            System.out.println("No se encontró un viaje con ese ID.");
        }
    }

    public void ActualizarViaje(Scanner teclado) {
        System.out.print("ID a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        boolean actualizado = false;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == id) {
                System.out.print("Nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Nuevo tipo: ");
                actual.setTipo(teclado.nextLine());
                System.out.print("Nueva fecha inicio (yyyy-MM-dd HH:mm): ");
                actual.setFechaInicio(LocalDateTime.parse(teclado.nextLine(), this.formato));
                System.out.print("Nueva fecha fin (yyyy-MM-dd HH:mm): ");
                actual.setFechaFin(LocalDateTime.parse(teclado.nextLine(), this.formato));
                System.out.println("Viaje actualizado correctamente.");
                actualizado = true;
            }
        }
        if (!actualizado) {
            System.out.println("No se encontró un viaje con ese ID.");
        }
    }

    private void asociarClienteViaje(Scanner teclado) {
        System.out.print("ID del Cliente: ");
        int idCliente = teclado.nextInt();
        teclado.nextLine();

        Cliente clienteEncontrado = null;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Cliente && actual.getId() == idCliente) {
                clienteEncontrado = (Cliente) actual;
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

        if (clienteEncontrado == null) {
            System.out.println("Error: No existe un cliente con el ID " + idCliente);
        } else if (viajeEncontrado == null) {
            System.out.println("Error: No existe un viaje con el ID " + idViaje);
        } else {
            System.out.print("ID de la asociación ViajeCliente: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre/Descripción: ");
            String nombre = teclado.nextLine();

            ViajeCliente vc = new ViajeCliente(idAsoc, nombre);
            vc.setCliente(clienteEncontrado);
            vc.setViaje(viajeEncontrado);
            clienteEncontrado.getMisViajeCliente().add(vc);
            viajeEncontrado.getMisViajeCliente().add(vc);
            System.out.println("Cliente asociado al viaje con éxito.");
        }
    }

    private void asociarPlanViaje(Scanner teclado) {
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
            System.out.print("ID de la asociación PlanViaje: ");
            int idAsoc = teclado.nextInt();
            teclado.nextLine();
            System.out.print("Nombre de la asociación: ");
            String nombre = teclado.nextLine();

            PlanViaje pv = new PlanViaje(nombre, idAsoc);
            pv.setPlan(planEncontrado);
            pv.setViaje(viajeEncontrado);
            planEncontrado.getMisPlanViaje().add(pv);
            viajeEncontrado.getMisPlanViaje().add(pv);
            System.out.println("Plan asociado al viaje con éxito.");
        }
    }

    private void asignarVehiculoAItinerario(Scanner teclado) {
        System.out.print("ID del Itinerario: ");
        int idItinerario = teclado.nextInt();
        teclado.nextLine();

        Itinerario itEncontrado = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getId() == idItinerario) {
                    itEncontrado = actual2;
                }
            }
        }

        if (itEncontrado == null) {
            System.out.println("Error: No existe un itinerario con el ID " + idItinerario);
        } else {
            System.out.print("Tipo de vehículo (1 - Aeronave | 2 - Carro): ");
            int tipo = teclado.nextInt();
            teclado.nextLine();
            System.out.print("ID del Vehículo: ");
            int idVehiculo = teclado.nextInt();
            teclado.nextLine();

            Vehiculo vehiculoEncontrado = null;
            if (tipo == 1) {
                for (Aerolinea actual : this.agencia.getMisAerolineas()) {
                    for (Aeronave actual2 : actual.getMisAeronaves()) {
                        if (actual2.getId() == idVehiculo) {
                            vehiculoEncontrado = actual2;
                        }
                    }
                }
            } else if (tipo == 2) {
                for (Hotel actual : this.agencia.getMisHoteles()) {
                    for (Carro actual2 : actual.getMisCarros()) {
                        if (actual2.getId() == idVehiculo) {
                            vehiculoEncontrado = actual2;
                        }
                    }
                }
            }

            if (vehiculoEncontrado == null) {
                System.out.println("Error: No existe un vehículo con el ID " + idVehiculo);
            } else {
                System.out.print("ID del Vuelo/ServicioTransporte: ");
                int idVuelo = teclado.nextInt();
                teclado.nextLine();
                System.out.print("Nombre del servicio: ");
                String nombre = teclado.nextLine();
                System.out.print("Fecha inicio (yyyy-MM-dd HH:mm): ");
                LocalDateTime fechaInicio = LocalDateTime.parse(teclado.nextLine(), this.formato);
                System.out.print("Fecha fin (yyyy-MM-dd HH:mm): ");
                LocalDateTime fechaFin = LocalDateTime.parse(teclado.nextLine(), this.formato);
                System.out.print("Costo del servicio: ");
                double costo = teclado.nextDouble();
                teclado.nextLine();

                Vuelo vuelo = new Vuelo(idVuelo, nombre, fechaInicio, fechaFin, costo);
                vuelo.setVehiculo(vehiculoEncontrado);
                itEncontrado.setVuelo(vuelo);
                System.out.println("Vehículo asignado al itinerario con éxito.");
            }
        }
    }

    private void asignarOrigenDestino(Scanner teclado) {
        System.out.print("ID del Viaje: ");
        int idViaje = teclado.nextInt();
        teclado.nextLine();

        Viaje viajeEncontrado = null;
        for (Viaje actual : this.agencia.getMisViajes()) {
            if (actual.getId() == idViaje) {
                viajeEncontrado = actual;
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

        if (viajeEncontrado == null) {
            System.out.println("Error: No existe un viaje con el ID " + idViaje);
        } else if (munEncontrado == null) {
            System.out.println("Error: No existe un municipio con el ID " + idMun);
        } else {
            System.out.println("1 - Asignar como Origen");
            System.out.println("2 - Asignar como Destino");
            System.out.print("Opción: ");
            int tipo = teclado.nextInt();
            teclado.nextLine();

            if (tipo == 1) {
                viajeEncontrado.setOrigen(munEncontrado);
                System.out.println("Origen asignado al viaje con éxito.");
            } else if (tipo == 2) {
                viajeEncontrado.setDestino(munEncontrado);
                System.out.println("Destino asignado al viaje con éxito.");
            } else {
                System.out.println("Opción no válida.");
            }
        }
    }
}