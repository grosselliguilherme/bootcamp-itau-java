/*Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá 
continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o 
primeiro número devem ser ignorados*/

import java.util.Scanner;

public class Exercicio204 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro numero:");
        var number = scanner.nextInt();
        while(true){
            System.out.println("Informe o numero para verificacao");
            var toVerify = scanner.nextInt();
            if(toVerify < number){
                System.out.printf("Informe um numero maior que %s\n", number);
                continue;
            }
            var result = toVerify % number;
            System.out.printf("%s %% %s = %s\n", toVerify, number, result);
            if(result != 0) break;
        }
    }
}