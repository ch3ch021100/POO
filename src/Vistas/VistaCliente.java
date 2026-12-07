package Vistas;

import Modelos.*;

import java.util.Scanner;

public class VistaCliente {
    Agencia agencia;

    public VistaCliente(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera) {
            try {
                System.out.println("CLIENTES");
                System.out.println("1 - Listar Clientes");
                System.out.println("2 - Agregar Clientes");
                System.out.println("3 - Buscar Clientes");
                System.out.println("4 - Eliminar Clientes");
                System.out.println("5 - Actualizar Clientes");
                System.out.println("6 - Asignar Cliente a un Viaje");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                if (opcion == 1) {
                    this.ListarClientes();
                } else if (opcion == 2) {
                    this.AgregarClientes(teclado);
                } else if (opcion == 3) {
                    this.BuscarClientes(teclado);
                } else if (opcion == 4) {
                    this.EliminarClientes(teclado);
                } else if (opcion == 5) {
                    this.ActualizarClientes(teclado);
                } else if (opcion == 6) {
                    this.asociarClienteViaje(teclado);
                }
                else if (opcion == 0) {
                    bandera = false;
                } else {
                    System.out.println("Opción no válida.");
                }

            } catch (Exception e) {
                System.out.println("Has ingresado una opción incorrecta");
                teclado.nextLine(); // Limpiar el error del buffer
            }
        }
    }

    public void ListarClientes() {
        boolean hayClientes = false;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Cliente) {
                System.out.println("ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Edad: " + actual.getEdad() +
                        " | Teléfono: " + actual.getTelefono() +
                        " | Correo: " + actual.getCorreo() +
                        " | Dirección: " + ((Cliente) actual).getDireccion());
                hayClientes = true;
            }
        }
        if (!hayClientes) {
            System.out.println("No hay clientes registrados.");
        }
    }

    public void AgregarClientes(Scanner teclado) {
        System.out.print("Ingrese el ID del cliente: ");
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
        System.out.print("Ingrese la dirección: ");
        String direccion = teclado.nextLine();

        Cliente nuevoCliente = new Cliente(id, nombre, edad, telefono, correo, direccion);
        this.agencia.getMisUsuarios().add(nuevoCliente);
        System.out.println("Cliente agregado con éxito.");
    }

    public void BuscarClientes(Scanner teclado) {
        System.out.print("Ingrese el ID del cliente a buscar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Cliente && actual.getId() == id) {
                System.out.println("Encontrado -> ID: " + actual.getId() +
                        " | Nombre: " + actual.getNombre() +
                        " | Edad: " + actual.getEdad() +
                        " | Teléfono: " + actual.getTelefono() +
                        " | Correo: " + actual.getCorreo() +
                        " | Dirección: " + ((Cliente) actual).getDireccion());
                return;
            }
        }
        System.out.println("No se encontró un cliente con ese ID.");
    }

    public void EliminarClientes(Scanner teclado) {
        System.out.print("Ingrese el ID del cliente a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        Usuario aEliminar = null;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Cliente && actual.getId() == id) {
                aEliminar = actual;
                break;
            }
        }

        if (aEliminar != null) {
            this.agencia.getMisUsuarios().remove(aEliminar);
            System.out.println("Cliente eliminado correctamente.");
        } else {
            System.out.println("No se encontró un cliente con ese ID.");
        }
    }

    public void ActualizarClientes(Scanner teclado) {
        System.out.print("Ingrese el ID del cliente a actualizar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        for (Usuario actual : this.agencia.getMisUsuarios()) {
            if (actual instanceof Cliente && actual.getId() == id) {
                System.out.print("Ingrese el nuevo nombre: ");
                actual.setNombre(teclado.nextLine());
                System.out.print("Ingrese la nueva edad: ");
                actual.setEdad(teclado.nextInt());
                teclado.nextLine();
                System.out.print("Ingrese el nuevo teléfono: ");
                actual.setTelefono(teclado.nextLong());
                teclado.nextLine();
                System.out.print("Ingrese el nuevo correo: ");
                actual.setCorreo(teclado.nextLine());
                System.out.print("Ingrese la nueva dirección: ");
                ((Cliente) actual).setDireccion(teclado.nextLine());

                System.out.println("Cliente actualizado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un cliente con ese ID.");
    }
    public void asociarClienteViaje(Scanner teclado) {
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
            System.out.print("Nombre o descripción: ");
            String nombre = teclado.nextLine();

            ViajeCliente vc = new ViajeCliente(idAsoc, nombre);
            vc.setCliente(clienteEncontrado);
            vc.setViaje(viajeEncontrado);
            clienteEncontrado.getMisViajeCliente().add(vc);
            viajeEncontrado.getMisViajeCliente().add(vc);
            System.out.println("Cliente asociado al viaje con éxito.");
        }
    }
}






