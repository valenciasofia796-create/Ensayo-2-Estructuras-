
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese el primer número entero: ");
        int num1 = entrada.nextInt();
        
        System.out.print("Ingrese el segundo número entero: ");
        int num2 = entrada.nextInt();
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));
        
        // Validación para evitar error matemático al dividir por cero
        if (num2 != 0) {
            System.out.println("División: " + ((double)num1 / num2));
            System.out.println("Residuo: " + (num1 % num2));
        } else {
            System.out.println("División y Residuo: No se puede calcular (división por cero).");
        }
        
        entrada.close();
    }
}
    
