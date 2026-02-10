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
public class tabla {
     public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese un numero ");
        int num = sc.nextInt();
        for (int i = 0 ; i < 10; i++) {
            System.out.println( (i+1) + " x " + num + " = " +(num*(i+1)));
        }
            
        }
       
}
