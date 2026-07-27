/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SOFIA
 */
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese un número del 1 al 7: ");
        int dia = entrada.nextInt();
        
        switch (dia) {
            case 1: System.out.println("1 -> Lunes"); break;
            case 2: System.out.println("2 -> Martes"); break;
            case 3: System.out.println("3 -> Miércoles"); break;
            case 4: System.out.println("4 -> Jueves"); break;
            case 5: System.out.println("5 -> Viernes"); break;
            case 6: System.out.println("6 -> Sábado"); break;
            case 7: System.out.println("7 -> Domingo"); break;
            default: System.out.println("Número incorrecto. Debe ser entre 1 y 7.");
        }
        
        entrada.close();
    }
}
