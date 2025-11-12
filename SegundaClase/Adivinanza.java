package SegundaClase;

/* Pide al usuario que adivine un número secreto. Tiene 3 intentos, si adivina imprimimos "Ganaste" caso contrario se imprime Perdite */

/* 
 1. Importar la clase Scanner.
 2. Definir el numero secreto. Dos maneras, quemar una variable o generarlo aleatoriamente.
 3. Definir el bucle while para los 3 intentos.
4. Pedir al usuario que ingrese un numero.
5. Comparar el numero ingresado con el numero secreto.
    6. Si es igual imprimir "Ganaste" y salir del bucle.
    7. Si no es igual imprimir "Perdiste" y continuar el bucle.
*/

import java.util.Scanner;

public class Adivinanza {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numeroSecreto = 7; // Numero quemado
        int intentos = 3;

        // Mientras una condicion se cumpla hago el bloque de codigo
        // Mientras tengamos intentos vamos a evaluar si un intento es igual al numero secreto
        while (intentos > 0){
            System.out.println("Adivina el numero secreto (entre 1 y 10): ");
            int intento = sc.nextInt();
            if (intento == numeroSecreto){
                System.out.println("Ganaste!");
                break; // Salir del bucle
            } else if (intento != numeroSecreto && intentos > 1){
                intentos--;
                System.out.println("Perdiste! Te quedan " + intentos + " intentos.");
            } else {
                intentos--;
                System.out.println("Se te acabaron los intentos. El numero secreto era: " + numeroSecreto);
            }
        } 


    }
    
}
