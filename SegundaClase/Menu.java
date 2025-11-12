package SegundaClase;

/*Crea un programa que:

Tenga un arreglo de enteros con valores predefinidos.

Muestre un menú con opciones (usando switch-case):

1.Mostrar todos los números

2.Mostrar solo pares

3.Mostrar solo impares

4.Calcular la suma total

5.Salir

Ejecute la acción correspondiente según la opción que el usuario elija. */
import java.util.Scanner;


public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // GENERAR UN ARREGLO DE ENTEROS CON VALORES PREDEFINIDOS
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; 
        int opcion;

        System.out.println("Menu:");
        System.out.println("1. Mostrar todos los numeros");
        System.out.println("2. Mostrar solo pares");
        System.out.println("3. Mostrar solo impares");
        System.out.println("4. Calcular la suma total");
        System.out.println("5. Salir");

        opcion = sc.nextInt();

        switch(opcion){
            case 1:
                System.out.println("Todos los numeros:");
                // Para cada entero numero en el arreglo numeros
                for (int numero : numeros){
                    System.out.println(numero);
                }
                break;
            case 2:
                System.out.println("Numeros pares:");
                // Para cada entero numero en el arreglo numeros
                for (int numero : numeros){
                    // Evaluar si el numero es par
                    if (numero % 2 == 0) {
                        // Si es par, imprimo el numero
                        System.out.println(numero);
                    }
                }
                break;
            case 3:
                System.out.println("Numeros impares:");
                for (int numero : numeros){
                    if (numero % 2 != 0) {
                        System.out.println(numero);
                    }
                }
                break;
            case 4:
                int suma = 0;
                // Para cada numero en el arreglo numeros
                for (int numero : numeros){
                    // Sumo el numero a la variable suma
                    suma += numero;
                }
                System.out.println("Suma total: " + suma);
                break;
            case 5:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opcion invalida.");
        }

    }
}
