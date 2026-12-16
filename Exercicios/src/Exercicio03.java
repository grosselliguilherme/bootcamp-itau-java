//Escreva um codigo que receba a base e a altura de um retangulo, calcule sua area e exiba na tela
//formula: area=base*altura

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o comprimento da base do retangulo:");
        var base = scanner.nextFloat();
        System.out.println("Digite o comprimento da altura do retangulo:");
        var altura = scanner.nextFloat();
        var area = base*altura;
        System.out.printf("Retangulo possui area = %s medidas²5\n", area);
    }
}
