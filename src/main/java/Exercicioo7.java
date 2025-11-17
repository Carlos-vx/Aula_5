
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Exercicioo7 {

    public static void main(String[] args) {

        float salario;
        float porcentagem = (float) ((float) 30.0 / 100.0);
        Scanner pastel = new Scanner(System.in);

        //sistema
        System.out.println("Digite o valor do seu salari para saber se vai ganhar o aumento de 30 % : ");
        salario = pastel.nextFloat();
        pastel.nextLine();

        float aumento = (salario * porcentagem);
        float aumentoFinal = (salario + aumento);

        //Condicionais
        if (salario <= 500) {
            System.out.println("Você teve um aumento de " + aumento + " e o valor total ficou de " + aumentoFinal);
        } else if (salario < 0) {
            System.out.println("Valores abaixo de 0 não podem recebem aumento !!!!!!!");
        } else if (salario > 500) {
            System.out.println("Você não ira receber o aumento !!!!!!");
        }

    }

}
