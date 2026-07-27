import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int suma = 0;
        
        System.out.println("A continuación, ingrese 10 números enteros:");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            suma += entrada.nextInt();
        }
        
        double promedio = (double) suma / 10;
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        
        entrada.close();
    }
}