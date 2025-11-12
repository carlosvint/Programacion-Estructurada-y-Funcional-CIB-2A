package SegundaClase;

import java.util.InputMismatchException;

/*Crea un programa que lea una temperatura en grados Celsius e imprima su equivalente en Fahrenheit. 
Fórmula: F = C * 9/5 + 32 
1. Importar la clase Scanner.
2. Pedirle al usuario que ingrese la temperatura en grados Celsius. 
3. Convertir la temperatura de String a double.
4. Realizar la conversion matematica de C a F.
5. Imprimir el resultado. */

import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args){
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner sc = new Scanner(System.in);
        // Pedir al usuario que ingrese la temperatura en grados Celsius
        System.out.println("Ingrese la temperatura en grados Celsius: ");
        
        // Leer la entrada del usuario como un double
        String input = sc.nextLine();
        double celsius = Double.parseDouble(input);

        // Convertir la temperatura de Celsius a Fahrenheit
        double fahrenheit = celsius * 9/5 + 32;
        // Imprimir el resultado
        System.out.println(celsius + " grados Celsius son " + fahrenheit + " grados Fahrenheit.");
    }
    
}
