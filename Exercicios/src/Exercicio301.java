/*Escreva um código onde temos uma conta bancaria que possa realizar as seguintes operações:
- Consultar saldo
- consultar cheque especial
- Depositar dinheiro;
- Sacar dinheiro;
- Pagar um boleto.
- Verificar se a conta está usando cheque especial.
Siga as seguintes regras para implementar:
- A conta bancária deve ter um limite de cheque especial somado ao saldo da conta;
- O o valor do cheque especial é definido no momento da criação da conta, de acordo com o valor depositado na conta em sua criação;
- Se o valor depositado na criação da conta for de R$500,00 ou menos o cheque especial deve ser de R$50,00
- Para valores acima de R$500,00 o cheque especial deve ser de 50% do valor depositado;
- Caso o limite de cheque especial seja usado, assim que possível a conta deve cobrar uma taxa de 20% do valor usado do cheque especial. */

import java.util.Scanner;

public class Exercicio301 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Deposito inicial:");
        ContaBancaria conta = new ContaBancaria(scanner.nextDouble());
        int option = -1;

        do {
            System.out.println("Escolha uma opcao:");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar cheque especial");
            System.out.println("3 - Depositar dinheiro");
            System.out.println("4 - Sacar dinheiro");
            System.out.println("5 - Pagar um boleto");
            System.out.println("6 - Verificar se usando cheque especial");
            System.out.println("0 - Sair");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Saldo: R$" + conta.getSaldo());
                    break;
                case 2:
                    System.out.println("Cheque especial: R$" + conta.getLimiteCheque());
                    break;
                case 3:
                    System.out.print("Valor a depositar: R$");
                    conta.deposito(scanner.nextDouble());
                    break;
                case 4:
                    System.out.print("Valor a sacar: R$");
                    conta.saque(scanner.nextDouble());
                    break;
                case 5:
                    System.out.print("Valor do boleto: R$");
                    conta.boleto(scanner.nextDouble());
                case 6:
                    System.out.print("Usando cheque especial? ");
                    conta.verificaCheque();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção invalida, tente novamente!");
                    break;
            }
        } while (true);
    }
}
