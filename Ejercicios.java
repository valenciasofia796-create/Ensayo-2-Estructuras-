import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio1 {
    public static void main(String[] args) {
     
        Scanner entrada = new Scanner(System.in);
       
        String nombre;
        int edad;
        String carrera;
        double estatura;
        
       
        System.out.print("Por favor, ingrese su nombre: ");
        nombre = entrada.nextLine();
        
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();
        
     
        entrada.nextLine(); 
        
        System.out.print("Ingrese su carrera: ");
        carrera = entrada.nextLine();
        
        System.out.print("Ingrese su estatura (en metros, por ejemplo 1.70): ");
        estatura = entrada.nextDouble();
        
        
        System.out.println("\n--- Resumen de Datos ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");
        
        
        entrada.close();
    }
}
