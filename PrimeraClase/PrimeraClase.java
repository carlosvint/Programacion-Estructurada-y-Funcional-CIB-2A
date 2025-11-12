
public class PrimeraClase{
    public static void main(String[] args){
        // System.out.println("Hola Mundo");
        // int resultado = sumar(5, 7);
        // double producto = multiplicar(5.45, 7.21);
        // System.out.println("El resultado de la suma es: " + resultado);
        // System.out.println("El resultado de la multiplicacion es: " + producto);
        // String mensaje = bienvenida("Carlos");
        // System.out.println(mensaje);
        imprimir();
    }

    public static int sumar(int a, int b){
        return a + b;
    }

    public static double multiplicar(double x, double y){
        return x * y;
    }

    public static String bienvenida(String nombre){
        return "Bienvenido, " + nombre + "!";
    }

    public static void imprimir(){
        System.out.println("Imprime un mensaje.");
    }
}