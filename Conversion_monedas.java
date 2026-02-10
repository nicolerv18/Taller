/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios;
import java.util.Scanner;

/**
 *
 * @author Niki
 */
public class Conversion_monedas {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese el valor de dolares: ");
        int dolares = sc.nextInt();
        double conversion = dolares * 0.92;
        System.out.println("El valor en dolares es: " + conversion);
        
    
        
    }
    
    
}
