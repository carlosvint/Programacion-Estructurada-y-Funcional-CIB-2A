package SegundaClase;

/*Crea un programa que calcule el área y perímetro de un círculo.

Pide al usuario el radio (usa Scanner).

Convierte el radio de String a double.

Usa expresiones matemáticas y muestra los resultados con dos decimales. */

import java.util.Scanner;

public class PerimetroCirculo {
    public static void main(String[] args){
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner sc = new Scanner(System.in);
        // Pedir al usuario que ingrese el radio del circulo
        System.out.println("Ingrese el radio del circulo: ");
        String radio = sc.nextLine();

        double r = Double.parseDouble(radio);
        
        double perimetro = r * Math.PI * 2;
        double area = Math.PI * Math.pow(r, 2);

        System.out.printf("El perimetro del circulo es: %.2f%n", perimetro);
        System.out.println("El perimetro del circulo es: " + String.format("%.2f", perimetro));
        System.out.printf("El area del circulo es: %.2f%n", area);

    }     
}
