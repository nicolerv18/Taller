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
public class area {
    public static void main(String[] args) {
    
    Scanner sc= new Scanner( System.in);
    System.out.println("Ingrese la base: ");
    double base = sc.nextDouble();
    System.out.println("Ingrese la altura: ");
    double altura = sc.nextDouble();
    double perimetro = (base * 2) + (altura * 2);
    double area = base * altura;
        System.out.println("El perimetro es: "+ perimetro + "cm y el area es: "+ area + "cm2");
    
    
    }
    
}
