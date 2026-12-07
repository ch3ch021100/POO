package Vistas;

import Modelos.Agencia;
import Modelos.Cliente;
import Modelos.Guia;
import Modelos.Usuario;
import java.util.Scanner;

public class VistaUsuario {
    private Agencia agencia;

    public VistaUsuario(Agencia agencia) {
        this.agencia = agencia;
    }

    public void menu() {
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (bandera) {
            try {
                System.out.println("USUARIOS");
                System.out.println("1 - Clientes");
                System.out.println("2 - Guías");
                System.out.println("3 - Listar todos los Usuarios");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine();

                if (opcion == 1) {
                    VistaCliente vistaCliente = new VistaCliente(this.agencia);
                    vistaCliente.menu();
                } else if (opcion == 2) {
                    VistaGuia vistaGuia = new VistaGuia(this.agencia);
                    vistaGuia.menu();
                } else if (opcion == 3) {
                    this.listarUsuarios();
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

    public void listarUsuarios() {
        boolean hay = false;
        for (Usuario actual : this.agencia.getMisUsuarios()) {
            String rol = "Usuario";
            if (actual instanceof Cliente) {
                rol = "Cliente";
            } else if (actual instanceof Guia) {
                rol = "Guía";
            }
            System.out.println("Rol: " + rol +
                    " | ID: " + actual.getId() +
                    " | Nombre: " + actual.getNombre() +
                    " | Edad: " + actual.getEdad() +
                    " | Teléfono: " + actual.getTelefono() +
                    " | Correo: " + actual.getCorreo());
            hay = true;
        }
        if (!hay) {
            System.out.println("No hay usuarios registrados.");
        }
    }
}