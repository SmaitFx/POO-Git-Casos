// caso2/EstudianteInteractivo.java
import java.util.Scanner;

public class EstudianteInteractivo {
    private String nombre;
    private int edad;
    private String carrera;
    
    public EstudianteInteractivo(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nombre del estudiante: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        
        System.out.print("Carrera: ");
        String carrera = scanner.nextLine();
        
        EstudianteInteractivo estudiante = new EstudianteInteractivo(nombre, edad, carrera);
        estudiante.mostrarDatos();
        
        scanner.close();
    }
}