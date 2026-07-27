
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad = 0;
        double suma = 0;
        double numero = 0;
        
        System.out.println("Ingrese números positivos (escriba un número negativo para terminar):");
        
        while (true) {
            System.out.print("Ingrese un número: ");
            numero = entrada.nextDouble();
            
            if (numero < 0) {
                break; // Termina el bucle si es negativo
            }
            
            cantidad++; // Contar el número
            suma += numero; // Sumar el número
        }
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
        
        entrada.close();
    }
}
