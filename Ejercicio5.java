/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese una calificación entre 0 y 10: ");
        double nota = entrada.nextDouble();
        
        if (nota >= 9 && nota <= 10) {
            System.out.println("Excelente");
        } else if (nota >= 8 && nota < 9) {
            System.out.println("Muy Bueno");
        } else if (nota >= 7 && nota < 8) {
            System.out.println("Bueno");
        } else if (nota >= 5 && nota < 7) {
            System.out.println("Regular");
        } else if (nota >= 0 && nota < 5) {
            System.out.println("Deficiente");
        } else {
            System.out.println("La calificación ingresada no está en el rango de 0 a 10.");
        }
        
        entrada.close();
    }
}
