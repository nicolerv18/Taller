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
public class hasta0 {
     public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        int suma = 0;
        int sump=0;
        int num;
        do {
            System.out.println("Ingresa el numero ");
             num = sc.nextInt();
            if (num < 0){
                suma= suma+num;
            }else{
                sump= sump+num;
            }  
        }while(num != 0);
        
         System.out.println("La suma de numeros negativos es: " +sump);
         System.out.println("La suma de numeros negativos es: "+ suma);
        }
}
     
                

        
    