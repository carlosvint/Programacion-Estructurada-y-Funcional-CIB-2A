package CuartaClase;

import java.util.Scanner;

public class Estudiante {
    
    private String nombre;
    private String apellido;
    private String carrera;
    private int edad;
    private double[] notas; //Arreglo vacio para especificar las notas
    private String[] comentarios = new String[]{
        "Semana 1: ", "Semana 2: ", "Semana 3: ", "Semana 4: ", "Semana 5: ", "Semana 6: ", "Semana 7: ", "Semana 8: "};

    public static String universidad = "Universidad Internacional del Ecuador";
    public static int contadorEstudiantes = 0;

    //Arreglo: Lo podemos inicializar vacio con posiciones. El tamaño del arreglo depende de las posiciones que yo especifique.
    //Arreglo: Lo podemos inicializar con informacion. El tamaño del arreglo depende de la cantidad de data con la que le inicializo

    // Constructor
    // Generar una instancia del objeto estudiante con el nombre y la cantidad de notas.
    
    public Estudiante(String nombreEstudiante, String apellidoEstudiante, String carreraEstudiante, int cantidadNotas){
        this.nombre = nombreEstudiante;
        this.apellido = apellidoEstudiante;
        this.carrera = carreraEstudiante;
        this.notas = new double[cantidadNotas];
        Estudiante.contadorEstudiantes ++;
    }

    public String getNombre(){
        return nombre;
    }

    public void ingresarNotas(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresar notas para estudiante " + nombre + ' ' + apellido);

        for (int i = 0; i < notas.length; i++){
            System.out.println("Ingresar nota " + (i+1) + ": ");
            double nota = sc.nextDouble(); 
            notas[i] = nota;
        }

    }

    public void mostrarNotas(){
        System.out.println("Notas del estudiante " + nombre + ' ' + apellido);
        for (int i=0; i < notas.length; i++){
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
    }

    public double calcularPromedio(){
        double suma = 0;
        for (double nota: notas){
            suma += nota;
        }
        return suma / notas.length;
    }
}


class Curso{
    public String nombre;
    private Estudiante[] estudiantes;
    private int contador = 0; 

    //Constructor curso
    public Curso(String nombre, int cantidadEstudiantesMaxima){
        this.nombre = nombre;
        this.estudiantes = new Estudiante[cantidadEstudiantesMaxima];
    }

    public void agregarEstudiante(Estudiante e){
        estudiantes[contador] = e;
        contador ++;
        // Estudiante.contadorEstudiantes ++;
    }

    public void mostrarEstudiantes(){
        System.out.println("Estudiantes del curso " + nombre + ": ");
        // for (int i = 0; i < contador; i++){
        //     System.out.println(estudiantes[i].getNombre());
        // }
        for (Estudiante e: estudiantes){
            if (e != null){
                System.out.println(e.getNombre());
            }
        }
    }

    public double calcularPromedio(){
        double suma = 0;
        for (Estudiante e: estudiantes){
            if (e == null){
                continue;
            }
            suma += e.calcularPromedio();
        }
        return suma / contador;
    }

} 

class Main{
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Juan", "Perez", "Ingenieria", 3);
        System.out.println(Estudiante.contadorEstudiantes);

        Estudiante e2 = new Estudiante("Maria", "Lopez", "Medicina", 4);
        e.universidad = "Otra Universidad";
        System.out.println(e2.universidad);
        System.out.println(Estudiante.contadorEstudiantes);

        // for (Curso c: new Curso[]{new Curso("Programacion", 2), new Curso("Matematicas", 3)}){
        //     Scanner sc = new Scanner(System.in);

        //     System.out.println("Curso: " + c.nombre);
        //     System.out.println("Ingresar cantidad de estudiantes a agregar: ");
        //     int cantidadEstudiantes = sc.nextInt();

        //     for (int i = 0; i < cantidadEstudiantes; i++){
        //         System.out.println("Ingresar nombre del estudiante " + (i + 1) + ": ");
        //         String nombre = sc.next();
                
        //         System.out.println("Ingresar apellido del estudiante " + (i + 1) + ": ");
        //         String apellido = sc.next();

        //         System.out.println("Ingresar carrera del estudiante " + (i + 1) + ": ");
        //         String carrera = sc.next();

        //         System.out.println("Ingresar cantidad de notas del estudiante " + (i + 1) + ": ");
        //         int cantidadNotas = sc.nextInt();

        //         Estudiante e = new Estudiante(nombre, apellido, carrera, cantidadNotas);
        //         e.ingresarNotas();
        //         c.agregarEstudiante(e);
        //         System.out.println(Estudiante.contadorEstudiantes);
                
        //     }
        //     // c = ['Estudiante1', null]
        //     c.mostrarEstudiantes();
        //     double promedioCurso = c.calcularPromedio();
        //     System.out.println("Promedio del curso " + c.nombre + ": " + promedioCurso);
        // }

    }
}


