//Escreva um codigo que receba o nome e a idade de 2 pessoas e imprima a diferença entre elas

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o nome da primeira pessoa:");
        var nome1 = scanner.next();
        System.out.println("Digite a idade da primeira pessoa:");
        var idade1 = scanner.nextInt();
        System.out.println("Digite o nome da segunda pessoa:");
        var nome2 = scanner.next();
        System.out.println("Digite a idade da segunda pessoa:");
        var idade2 = scanner.nextInt();
        int diferenca;
        if (idade1 > idade2){
            diferenca = idade1 - idade2;
        } else {
            diferenca = idade2 - idade1;
        }
        System.out.printf("%s e %s tem %s anos de diferenca\n", nome1, nome2, diferenca);
    }
}
