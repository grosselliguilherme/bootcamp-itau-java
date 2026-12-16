/*Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par 
e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números 
informados, incluindo os números informados e em ordem decrescente*/

import java.util.Scanner;

public class Exercicio203 {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro numero:");
        var numInicial = scanner.nextInt();
        System.out.println("Digite um número maior que o primeiro:");
        var numFinal = scanner.nextInt();
        if(numFinal >= numInicial){
            System.out.println("Escolha par ou impar (p/i)");
            var option = scanner.next();
            switch (option) {
                case "p", "P":
                    System.out.printf("Numeros pares descrescentes entre %s e %s:\n", numFinal, numInicial);
                    for(var n = numFinal; n >= numInicial; n--){
                        if(n%2==0){
                            System.out.println(n);
                        }
                    }
                    break;
                case "i", "I":
                    System.out.printf("Numeros impares descrescentes entre %s e %s:\n", numFinal, numInicial);
                    for(var n = numFinal; n >= numInicial; n--){
                        if(n%2!=0){
                            System.out.println(n);
                        }
                    }
                    break;        
                default:
                    System.out.println("Opcao invalida");
            }
        } else {
            System.out.println("Numero inicial maior que numero final!");
        }
    }
}
