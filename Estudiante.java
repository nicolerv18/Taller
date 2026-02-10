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
public class Estudiante {
    
    String name; 
    String matricula;
   double nota1;
    double  nota2;
    double nota3;

    public Estudiante(String name, String matricula, double nota1, double nota2, double nota3) {
        this.name = name;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    
    
 
   
    
    public void motrarEstudiante() {
        System.out.println("soy el estudiante " + name);
    }
    
    public double calcularPromedio(){
       double promedio = (nota1 + nota2 + nota3)/3;
       return promedio;
    }
    
    public void saberAprobado(){
        double nota= calcularPromedio();
        if (nota >= 3){
            System.out.println("Aprobado");
        }else {
            System.out.println("Reprobado");
        }
    }
}

