//Escreva um codigo que receba o tamanho de um lado do quadrado, calcule sua area e exiba na tela
//formula: area quadrado = lado*lado

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o comprimento do lado do quadrado:");
        var lado = scanner.nextFloat();
        var area = lado*lado;
        System.out.printf("Quadrado de lado %s, possui area = %s medidas²\n", lado, area);
    }
}
