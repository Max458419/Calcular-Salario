/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculosalario;
import java.util.Scanner;

/**
 *
 * @author ORTEL
 */
public class CalculoSalario {
    public static double calcularSalarioSemanal(double pagoHora, int horasSemanales) {
        double salarioTotal = pagoHora * horasSemanales;
        
        return salarioTotal;
    }

    public static void main(String[] args) {
        double precioPorHora = 15.50;
        int horas = 40;
        
        double resultado = calcularSalarioSemanal(precioPorHora, horas);
        
        System.out.println("El salario total de la semana es: $" + resultado);
    }
}
   

    
    

