
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicio6 {
    public static void main (String [] args) {
        
        System.out.println ("Digite dois numeros e depois escolha umas das opções abaixo");
        
        //variaveis
        float num1;
        float num2;
        int escolhido;
        Scanner resultado = new Scanner (System.in);
        
        //Sistema
        System.out.println("Digite o primeiro numero : ");
        num1 = resultado.nextFloat ();
        resultado.nextLine ();
        
        System.out.println("Digite o segundo numero : ");
        num2 = resultado.nextFloat ();
        resultado.nextLine ();
        
        float media = (num1 + num2)/2;
        float produto = (num1 * num2);
        float diferenca1 = ( num1 - num2 );
        float diferenca2 = (num2 - num1);
        
        System.out.println("Escolha uma das opções abaixo : ");
        System.out.println("1" + " Media entre esses dois numeros");
        System.out.println("2" + " Diferença do maior pelo menor");
        System.out.println("3" + " Produto entre esses dois numeros");
        
        System.out.println("Digite o numero escolhido aqui : ");
        escolhido = resultado.nextInt ();
        resultado.nextLine ();
        
        //Condicionais
        if (escolhido == 1) {
            System.out.println("A diferença entre esses dois numeros é : " + media);
        } else if (escolhido == 2) {
            if (num1 > num2) {
                System.out.println("O maior é " + num1 + " e essa é a diferença entre eles" + diferenca1);
            } else if (num2 > num1) {
                System.out.println("O maior é " + num2 + " e essa é a diferença entre eles" + diferenca2);
            }
        } else if (escolhido == 3) {
            System.out.println("Esse é o produto dos numeros escolhidos : " + produto);
        } else {
            System.out.println("Essa opção não esta listada");
        }
        
        
    }
    
    
}
