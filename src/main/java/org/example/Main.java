package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    String verde="\u001B[32m";
        System.out.println(verde+"Licorera donde Juancho");

        System.out.println(" 1. coctel bloody mary --->38000🥂");
        System.out.println(" 2. coctel mimosa --->25000🥂");
        System.out.println(" 3. coctel mojito --->35000🥂");
        System.out.println(" 4. coctel de biche --->24000🥂");
        System.out.println(" 5. coctel de flores --->28000🥂");
        System.out.println(" 6. coctel  cucaracho --->30000🥂");
        System.out.println(" 7. coctel paisa --->18000🥂");
        System.out.println(" 8. coctel refajo colombiano--->20000🥂");

        System.out.println("Bienvenido... queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;
        Scanner leerTeclado=new Scanner(System.in);

        System.out.println("¿cual es su nombre?: 🧑");
        nombreCliente=leerTeclado.nextLine();

        System.out.println("¿como se llama el acompañante?: 👩‍🦰");
        nombreAcompañante=leerTeclado.nextLine();

        System.out.println("¿cual es tu telefono?: 📱");
        telefonoCliente=leerTeclado.nextLine();

        System.out.println("Tus datos recogidos: ");
        System.out.println("Su nombre es: "+nombreCliente);
        System.out.println("Su acompañante es:"+nombreAcompañante);
        System.out.println("Su telefono es:"+telefonoCliente);

        System.out.println("registrando tu orden: 📒");
        Integer opcionMenu=100;
        Integer cantidadPedidaCliente;
        Integer cantidadPedidaAcompañante;

        while (opcionMenu!=9){
            System.out.println("Digita una opcion");
            opcionMenu=leerTeclado.nextInt();

            //Evaluando el pedido
            if (opcionMenu==1){
                System.out.println("Elegiste Boody Mery: 🍷");
                System.out.println("Cuantos cocreles lleva el pedido?");
                cantidadPedidaCliente=leerTeclado.nextInt();
                System.out.println(" El cliente pidio"+cantidadPedidaCliente);

            }else if (opcionMenu==2){
                System.out.println("Elegiste Mimosa: 🍸");
                System.out.println("Cuantos cocreles lleva el pedido?");
                cantidadPedidaCliente=leerTeclado.nextInt();
                System.out.println(" El cliente pidio"+cantidadPedidaAcompañante);

            }else{

            }

        }

    }
}