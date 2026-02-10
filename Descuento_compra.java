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
import java.util.Scanner;
public class Descuento_compra {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese el  valor de la compra");
        double compra = sc.nextDouble();
        if (compra > 100){
            double total =  compra - (compra * 0.10);
            System.out.println("El valor de la compra es : " + total);
            
        }else {
            System.out.println("El valor de la compra sigue siendo " + compra);
        }
        }
            
        }
        
     
    


    
