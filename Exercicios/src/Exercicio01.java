//Escreva um codigo que receba o nome e o ano de nascimmento de alguem e imprima na tela a mensagem:
//"Ola 'Fulano', voce tem 'X' anos"

import java.time.OffsetDateTime;
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        var baseYear = OffsetDateTime.now().getYear();
        var scanner = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        var nome = scanner.next();
        System.out.println("Digite seu ano de nascimento:");
        var ano = scanner.nextInt();
        var idade = baseYear - ano;
        System.out.printf("Ola %s, voce tem %s anos\n", nome, idade);
    }
}
