package TerceraClase;

import java.util.Scanner;

public class Auto {

    //Atributos
    public String marca;
    public String modelo;
    public int anio;
    private double precio = 100000;
    public String owner;
    public boolean multas; 
    public double deuda;

    public Auto(){
        //Constructor vacio
    }

    //Constructor -- Nos dice para construir un objeto del tipo AUTO, hay que tener un minimo de atributos.
    public Auto(String marcaAuto, String modelo, int anio){
        //this.marca hace referencia al atributo marca, y = marca hace referencia al argumento que se utiliza en el constructor.
        //this hace referencia al objeto que estamos.
        this.marca = marcaAuto;
        this.modelo = modelo;
        this.anio = anio;

    }

    //Metodos
    void publicar() {
        System.out.println("El auto " + marca + modelo + anio + " fue publicado para la venta.");
    }

    double calcularImpuestos(){
        double costoTotal = precio * 1.15;
        return costoTotal;
    }

    void vender(String nuevoComprador){
        owner = nuevoComprador;
    }

    private double calcularDeudaMultas(){
        if (multas){
            deuda = 5000;
        } else {
            deuda = 0;
        }
        return deuda;
    }

    //Getters 
    public double getPrecio(){
        return precio;
    }

    //Setters
    public void setPrecio(double nuevoPrecio){
        precio = nuevoPrecio;
    }

}

class Main {
    public static void main(String[] args) {
        //Crear un objeto del tipo auto
        // Auto toyota = new Auto("Toyota", "4Runner", 2008);
        // Auto fiat = new Auto("Fiat", "Uno", 2012);
        Auto toyota = new Auto();
        toyota.marca = "Toyota";
        toyota.modelo = "4Runner";
        toyota.anio = 2008;
        toyota.setPrecio(250000);
        double precio = toyota.getPrecio();
        double valorTotal =toyota.calcularImpuestos();
        // double multas = toyota.calcularDeudaMultas();

        System.out.println("El valor total del auto es: " + valorTotal);

        // for (String autoInfo : new String[]{"Honda,Civic,2020", "Ford,Focus,2018", "Chevrolet,Malibu,2019"}) {
        //     Auto auto = new Auto(autoInfo.split(",")[0], autoInfo.split(",")[1], Integer.parseInt(autoInfo.split(",")[2]));
        //     auto.publicar();
        //     System.out.println("Marca: " + auto.marca + " Modelo: " + auto.modelo + " Año: " + auto.anio);
        // }

        /*
         1. Definir un array con objetos Auto.
         2. Inicializar cada objeto Auto con la informacion que yo tengo.
         3. Publicar la info de cada objeto Auto.
         */

        // System.out.println("Marca: " + toyota.marca + " Modelo: " + toyota.modelo + " Año: " + toyota.anio);
        // Auto fiat = new Auto();
        // Auto mercedes = new Auto();

        Scanner sc = new Scanner(System.in);

        // toyota.marca = "Toyota";
        // fiat.marca = "FIAT";
        // mercedes.marca = "Mecedes Benz";

        // System.out.println("Por favor, ingrese el modelo del auto marca " + toyota.marca);
        // String modelo = sc.nextLine();

        // toyota.modelo = modelo;

        // System.out.println("Por favor, ingrese el año del auto marca " + toyota.marca);
        // String input = sc.nextLine();

        // int anio = Integer.parseInt(input);

        // toyota.anio = anio;

        // toyota.publicar();


    }
}
