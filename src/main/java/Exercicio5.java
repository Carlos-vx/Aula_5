
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicio5 {
    public static void main (String [] args) {
        
        System.out.println ("Sistema de colocar 2 numeros e escolher uma das operações matematicas");
        
        //Variaveis
        float num1;
        float num2;
        int numero;
        Scanner abacate = new Scanner (System.in);
        
        //Sistema
        System.out.println ("Digite o primeiro numero : ");
        num1 = abacate.nextFloat ();
        abacate.nextLine ();
        
        System.out.println ("Digite o segundo numero : ");
        num2 = abacate.nextFloat ();
        abacate.nextLine ();
        
        float media = (num1 + num2)/2;
        float produto = (num1 * num2);
        float divisao = (num1/num2);
        float subtracao = (num1 - num2);
        float subtracao1 = ( num2 - num1);
                
        System.out.println ("Digite um dos numeros a seguir : ");
        System.out.println("1" + " Media dos numeros digitados");
        System.out.println("2" + " Difereça do maior pelo menor");
        System.out.println("3" + " Produto pelos numeros digitados");
        System.out.println("4" + " Divisao do primeiro pelo segundo");
        
        System.out.println("Digite aqui : ");
        numero = abacate.nextInt ();
        abacate.nextLine ();
        
       
        //Condicionais
        if (numero == 1) {
            System.out.println("A media dos numeros digitados " + media);
        } else if (numero == 2) {
            if (num1 > num2) {
                System.out.println("O maior é " + num1 + "e essa é a diferença entre eles : " + subtracao);
            } else if (num2 > num1) {
                System.out.println("O maior é " + num2 + " e ese é diferença entre eles : " + subtracao1);
            }
        } else if  (numero == 3) {
            System.out.println("O produto pelos numeros digitados é  : " + produto);
        } else if (numero == 4) {
            System.out.println("A divisão do primeiro numero pelo segundo é : " + divisao);
        } else {
            System.out.println("O numero digitado não esta nas opções acima, tente denovo");
        }
        
    }
    
}
