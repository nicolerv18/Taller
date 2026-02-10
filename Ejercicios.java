/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Ejercicios {

    /**
     * @param args the command line arguments
     * Cálculo de salario semanal
      Un trabajador recibe un pago fijo por hora.
      El programa debe solicitar la cantidad de horas trabajadas en la semana y el pago por hora, y calcular el salario semanal total.
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Ingese el numero de horas trabjadas: ");
        int hour = sc.nextInt();
        System.out.println("ingrese el pago por hora");
        double price = sc.nextInt();
        double pago = hour* price;
        System.out.println("salario semanal es: " + pago);
        
    }
    
}
