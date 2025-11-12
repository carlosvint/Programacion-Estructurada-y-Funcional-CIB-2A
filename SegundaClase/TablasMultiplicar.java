package SegundaClase;

/*Pide un número entero y muestra su tabla de multiplicar del 1 al 10 usando un for. */

import java.util.Scanner;

public class TablasMultiplicar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero entero para ver su tabla de multiplicar: ");
        int numero = sc.nextInt();

        System.out.println("Tabla de multiplicar del " + numero + ": ");

        // Para cada numero del 1 al 10 lo vamos a multiplicar por el numero ingresado
        // Para cada i de 1 hasta 10 vamos a hacer: i * numero

        for (int i = 1; i <= 10; i++){
            int resultado = i * numero;
            System.out.println(numero + " * " + i + " = " + resultado);
        }
    }    
}
