/*Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC(IMC = peso/(altura * altura)) e seja exibida a mensagem de acordo com o resultado:
- Se for menor ou igual a 18,5 "Abaixo do peso";
- se for entre 18,6 e 24,9 "Peso ideal";
- Se for entre 25,0 e 29,9 "Levemente acima do peso";
- Se for entre 30,0 e 34,9 "Obesidade Grau I";
- Se for entre 35,0 e 39,9 "Obesidade Grau II (Severa)";
- Se for maior ou igual a 40,0 "Obesidade III (Mórbida)";*/

import java.util.Scanner;

public class Exercicio202 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Insira seu peso:");
        var peso = scanner.nextFloat();
        System.out.println("Insira sua altura:");
        var altura = scanner.nextFloat();
        var imc = peso/(altura * altura);
        if (imc <= 18.5){
            System.out.printf("IMC = %s. Abaixo do peso.\n", imc);
        } else if (imc >= 18.6 || imc <= 24.9){
            System.out.printf("IMC = %s. Peso ideal.\n", imc);
        } else if (imc >= 25.0 || imc <= 29.9){
            System.out.printf("IMC = %s. Sobrepeso.\n", imc);
        } else if (imc >= 30.0 || imc <= 34.9){
            System.out.printf("IMC = %s. Obesidade Grau I.\n", imc);
        } else if (imc >= 35.0 || imc <= 39.9){
            System.out.printf("IMC = %s. Obesidade Grau II (Severa).\n", imc);
        } else {
            System.out.printf("IMC = %s. Obesidade Grau III (Mórbida).\n", imc);
        }
    }
}
