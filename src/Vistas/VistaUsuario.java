package Vistas;

import Modelos.Agencia;

import java.util.Scanner;

public class VistaUsuario {
    Agencia agencia;
    public VistaUsuario(Agencia agencia) {this.agencia=agencia;
    }
    public void menu(){
        boolean bandera = true;
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        while (bandera){
            try{
                System.out.println("Usuarios");
                System.out.println("1 - Cliente");
                System.out.println("2 - Guia");
                System.out.println("0 - Salir");
                System.out.print("Opción: ");
                opcion = teclado.nextInt();
                if(opcion==1){
                    VistaCliente vistaCliente = new VistaCliente(agencia);
                    vistaCliente.menu();
                }
                else if(opcion==2){
                    VistaGuia vistaGuia = new VistaGuia(agencia);
                    vistaGuia.menu();
                }
                else if(opcion==0){
                    bandera = false;
                }
            }
            catch(Exception e){
                System.out.println("Haz ingresado una opción incorrecta");}
        }
    }
}
