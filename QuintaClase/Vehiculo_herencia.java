// package QuintaClase;

// public class Vehiculo_herencia {
//     protected String marca;
//     protected String modelo;
//     protected int anio;

//     public Vehiculo_herencia(String marca, String modelo, int anio){
//         this.marca = marca;
//         this.modelo = modelo;
//         this.anio = anio;
//     }

//     public void mostrarInfo(){
//         System.out.println(marca + " " + modelo + " " + anio);
//     }
// }

// class Auto extends Vehiculo_herencia {
//     protected static String picoyplaca = "Lunes";

//     public Auto(String marca, String modelo, int anio, String picoyplaca){
//         super(marca, modelo, anio);
//         // this.picoyplaca = picoyplaca;
//     }

//     public void abrirCajuela(){
//         System.out.println("Abriendo la cajuela del carro.");
//     }

//     public String getMarca(){
//         return marca;
//     }
// }

// class Main {
//     public static void main(String[] args) {
//         Vehiculo_herencia v1 = new Vehiculo_herencia("Toyota", "Prius", 2010);
//         v1.mostrarInfo();

//         Auto a1 = new Auto("Toyota", "4Runner", 2008, "Lunes");
//         a1.mostrarInfo();
//         a1.abrirCajuela(); 
//         System.out.println(a1.marca);
//         System.out.println(Auto.picoyplaca);

//         Vehiculo_herencia v2 = new Auto("Toyota", "Fortuner", 2020, "Martes");
//         v2.mostrarInfo();
//         }
// }