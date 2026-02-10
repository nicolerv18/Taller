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
public class condicional {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese el numero 1 : ");
        int num1 = sc.nextInt();
         System.out.println("Ingrese el numero 2 : ");
        int num2 = sc.nextInt();
        if (num1 > num2) {
    System.out.println("El número mayor es el " + num1);
} else if (num2 > num1) {
    System.out.println("El número mayor es el " + num2);
} else {
            System.out.println("los numeros son iguales");
}     
    }
    
    
}
