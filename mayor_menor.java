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
public class mayor_menor {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        int numma;
        int nummenor;
        int num;
        System.out.println("Ingresa el numero ");
             num = sc.nextInt();
             numma= num;
             nummenor=num;
        do {
            System.out.println("Ingresa el numero ");
             num = sc.nextInt();
            if ( num != -1 && num > numma ){
                numma = num;
            } if ( num != -1 && num < nummenor ){
                nummenor = num;
            }
                
        }while(num != -1);
        
         System.out.println( " El numero mayor es " +numma);
         System.out.println("El numero menor es "+ nummenor);

        }
    
}
