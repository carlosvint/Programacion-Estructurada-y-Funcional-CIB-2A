package QuintaClase;

public abstract class Animal {
    public String nombre;

    public Animal(String nombre){
        this.nombre = nombre;
    }

    public abstract void hacerSonido();

    public void dormir(){
        System.out.println(nombre + " esta dormido.");
    }
}

class Pajaro extends Animal {
    
    public Pajaro(String nombre){
        super(nombre);
    }

    @Override
    public void hacerSonido(){
        System.out.println("Pio pio");
    }

}