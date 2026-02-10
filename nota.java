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
public class nota {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese la calificaion del estudiante : ");
        int num1 = sc.nextInt();
        if (num1 > 60 ) {
    System.out.println("El estudiante aprobo");
} else {
    System.out.println("El Estudiante no aprobo " );
} 
    }
    
    
}
