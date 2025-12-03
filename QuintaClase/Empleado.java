package QuintaClase;

public class Empleado {
    public String nombre;
    protected double salario;

    public Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrar(){
        System.out.println(nombre + " - $" + salario);
    }
}

class EmpleadoTiempoCompleto extends Empleado {
    int horasSemanales;

    public EmpleadoTiempoCompleto(String nombre, double salario, int horas){
        super(nombre, salario);
        this.horasSemanales = horas;
    }
}

class EmpleadoMedioTiempo extends Empleado {
    int horasDiaras;

    public EmpleadoMedioTiempo(String nombre, double salario, int horas){
        super(nombre, salario);
        this.horasDiaras = horas;
    }

    @Override
    public void mostrar(){
        System.out.println(nombre + "(Medio Tiempo) - $" + salario + " -Horas diarias: " + horasDiaras);
    }
}

class Main {
    public static void main(String[] args) {
        EmpleadoTiempoCompleto e1 = new EmpleadoTiempoCompleto("Carlos", 200, 40);
        EmpleadoMedioTiempo e2 = new EmpleadoMedioTiempo("Alberto", 10, 4);

        e1.mostrar();
        e2.mostrar();
    }
}