package SextaClase;

public class Animal {

    public void hacerSonido(){
        System.out.println("El animal hace un sonido.");
    }

    public void dormir(){
        System.out.println("El animal esta dormido.");
    }
}

interface Mamifero {
    boolean PELO = true;
    void darALuz();
}

class Perro extends Animal implements Mamifero{
    @Override
    public void hacerSonido(){
        System.out.println("Guau guau.");
    }

    public void darALuz(){
        System.out.println("Han nacido 5 cachoros.");
    }
}

class Gato extends Animal implements Mamifero{
    @Override
    public void hacerSonido(){
        System.out.println("Miau.");
    }

    public void darALuz(){
        System.out.println("Han nacido 5 gatitos.");
    }
}


// class Main {
//     public static void main(String[] args) {
//         Animal a = new Animal();
//         Animal p = new Perro();
//         Animal g = new Gato();
//         Mamifero p1 = new Perro();
//         Mamifero g1 = new Gato();
//         Perro perro = new Perro();
//         perro.darALuz();
//         perro.hacerSonido();
//         perro.dormir();
//         p1.darALuz();
//         g1.darALuz();
//         a.hacerSonido();
//         p.hacerSonido();
//         g.hacerSonido();


//     }
// }