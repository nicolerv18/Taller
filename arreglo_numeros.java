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
public class arreglo_numeros {
     public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int [] arreglo = {2,4,6,8,10,12};
    boolean encontrado = false ;
     System.out.println("Ingresa el numero ");
             int num = sc.nextInt();
    for ( int i=0; i < 6; i++){   
            if ( arreglo[i] == num ){
                System.out.println("El numero si esta y es la posicion" + (i+1));
                encontrado = true;
            }
     
    }
    
    if (!encontrado) { // si nunca se encontró
            System.out.println("El numero NO esta en el arreglo");
        }

        
    }
        }
    

