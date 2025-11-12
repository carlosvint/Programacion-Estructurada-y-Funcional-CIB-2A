package SegundaClase;

/*Pide al usuario su edad y di si es menor, adulto o adulto mayor. 
    * Menor: 0-17
    * Adulto: 18-64
    * Adulto mayor: 65 o más
*/


/* Si fuera un numero de cedula podemos hacer que si/if len(cedula) == 10 entonces continua caso contrario/else imprime "Cedula invalida" */

import java.util.Scanner;

public class Edad {
    public static void main(String[] args){
        // Crear un objeto Scanner para leer la edad del usuario y vamos a pedir la edad
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su edad: ");
        int edad = sc.nextInt();

        if (edad < 18){
            System.out.println("Usted es menor de edad.");
            if (edad > 16) {
                System.out.println("Usted ya puede votar.");
            }
        } else if (edad >= 18 && edad < 65){
            System.out.println("Usted es adulto.");
        } else {
            System.out.println("Usted es adulto mayor.");
        }
    }
}
