
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String clave;
        
        do {
            System.out.print("Ingrese la contraseña: ");
            clave = entrada.nextLine();
        } while (!clave.equals("java2026")); // Repite mientras no sea igual
        
        System.out.println("Acceso concedido.");
        
        entrada.close();
    }
}