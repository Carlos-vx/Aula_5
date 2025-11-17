
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicio1 {
    public static void main (String [] args) {
        
        float num1;
        float num2;
        Scanner abacaxi = new Scanner (System.in);
        
        //Resultado
        System.out.println ("Digite o primeio numero : ");
        num1 = abacaxi.nextFloat ();
        abacaxi.nextLine ();
        
        System.out.println ("Digite o segundo numero : ");
        num2 = abacaxi.nextFloat ();
        abacaxi.nextLine ();
        
        //Condicionais 
        if (num1 > num2) {
            System.out.println ("O numero " + num1 + " é maior que o numero " + num2);
        } else if  (num2 > num1) {
            System.out.println ("O numero " + num2 + " é maior que o numero " + num1);
        } else if (num1 == num2) {
            System.out.println ("Os numeros são iguais !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        }
        
      
    }
    
    
}
