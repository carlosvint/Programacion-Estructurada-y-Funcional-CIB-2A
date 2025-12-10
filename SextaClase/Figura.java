package SextaClase;

public abstract class Figura {
    abstract double area();
}

class Circulo extends Figura {
    double radio;

    public Circulo(double radio){
        this.radio = radio;
    }

    @Override
    double area() {
        return Math.PI * radio * radio;
    }
}

class Cuadrado extends Figura {
    double lado;

    public Cuadrado(double lado){
        this.lado = lado;
    }

    @Override
    double area(){
        return lado * lado;
    }
}

// class Main {
//     public static void main(String[] args) {
//         // Circulo c = new Circulo(5);
//         // Circulo c2 = new Circulo(6);
//         // Cuadrado d = new Cuadrado(5);

//         // System.out.println(c.area());
//         // System.out.println(c2.area());
//         // System.out.println(d.area());

//         Figura[] figuras = {new Circulo(5),
//                             new Circulo(6),
//                             new Cuadrado(5),
//                             };

//         for (Figura f : figuras){
//             System.out.println("Area: " + f.area());
//         }
//     }
// }