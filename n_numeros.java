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
public class n_numeros {
     public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese un numero natural ");
        int N = sc.nextInt();
        int suma = 0;
        for (int i = 0 ; i < N; i++) {
             suma = suma  + (i+1);
            
        }
        
         System.out.println("La suma es : " + suma);
        }
}
