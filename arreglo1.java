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
public class arreglo1 {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int [] arreglo = new int[10];
     int numma=0 ;
    int nummenor=0  ;
    double suma=0;
     System.out.println("Ingresa el numero ");
             arreglo[0]  = sc.nextInt();
               numma = arreglo[0] ;
               nummenor = arreglo[0] ;
    for ( int i=1; i < 10; i++){
             System.out.println("Ingresa el numero ");
             arreglo[i]  = sc.nextInt();
            suma= suma+ arreglo[i];
            if ( arreglo[i]  > numma ){
                numma = arreglo[i] ;
            } if (arreglo[i]  < nummenor ){
                nummenor = arreglo[i] ;
            }
            
    }
        
        double promedio= suma/10;
         System.out.println( "el promedio es " + promedio );
         System.out.println( "Numero mayor " + numma );
         System.out.println( "Numero menor " + nummenor );

        }
    
    
}
