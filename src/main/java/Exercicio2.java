
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicio2 {
    public static void main (String [] args) {
        
        float num1;
        float num2;
        float num3;
        Scanner resultado = new Scanner (System.in);
        
        //Resultado
        System.out.println ("Digite o primeiro numero : ");
        num1 = resultado.nextFloat ();
        resultado.nextLine ();
        
        System.out.println("Digite o segundo numero : ");
        num2 = resultado.nextFloat ();
        resultado.nextLine ();
        
        System.out.println("Digite o terceiro numero : ");
        num3 = resultado.nextFloat ();
        resultado.nextLine ();
        
    
        //Condicionais
        if (num1 > num2) {
            System.out.println("O numero " + num1 + " é maior");
        } else if (num1 > num3) {
            System.out.println("O numero " + num1 + " é o maior");
        } else if (num2 > num1) {
            System.out.println("O numero " + num2 + " é o maior");
        } else if (num2 > num3) {
            System.out.println("O numero " + num2 + " é o maior");
        } else if (num3 > num1) {
            System.out.println("O numero " + num3 + " é o maior");
        } else if (num3 > num2) {
            System.out.println("O numero " + num3 + "é o maior");
    
    }
         if (num1 == num2) {
            System.out.println("O primeior numero  é igual ao segundo");
        } else if (num1 == num3) {
            System.out.println("O primeiro numero  é igual ao terceiro");
        } else if (num2 == num3) {
            System.out.println("O segundo numero é igual ao terceiro");
    }
        
        
        
    }
    
}
