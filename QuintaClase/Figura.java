package QuintaClase;

public interface Figura {
    double PI = 3.14;
    double calcularArea();
    double calcularPerimetro();
}

class Circulo implements Figura {
    public double radio;

    public Circulo(double radio){
        this.radio = radio;
    }

    public double calcularArea(){
        return Math.PI * radio * radio;
    }

    public double calcularPerimetro(){
        return PI * radio * 2;
    }
}

class Cuadrado implements Figura {
    public double lado;

    public Cuadrado(double lado){
        this.lado = lado;
    }

    public double calcularArea(){
        return lado * lado;
    }

    public double calcularPerimetro(){
        return 4 * lado;
    }
}

// class Main {
//     public static void main(String[] args) {
//         Figura f1 = new Circulo(5);
//         Figura f2 = new Cuadrado(5);

//         System.out.println(f1.calcularArea());
//         System.out.println(f2.calcularArea());
//     }
// }