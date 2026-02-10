/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios;

/**
 *
 * @author Niki
 */
public class main {
    public static void main(String[] args) {
        Estudiante es = new Estudiante("nicole", "Matriculada",3.4, 4.5 , 2.3);
        es.motrarEstudiante();
        System.out.println("El promedio fue de: " + es.calcularPromedio());
        es.saberAprobado();
        
    }
    
    
}
