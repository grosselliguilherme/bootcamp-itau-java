import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe seu nome:");
        var nome = scanner.next();
        System.out.println("Informe sua idade:");
        var idade = scanner.nextInt();
        System.out.println("Voce e emancipado? (s/n)");
        var isEmancipated = scanner.next().equalsIgnoreCase("s");
        /*if (idade >= 18) {
            System.out.println("Bem vindo!");
            System.out.printf("%s voce tem %s anos e pode dirigir.\n", nome, idade);
        } else if (idade >= 16 && isEmancipated ){
            System.out.printf("%s apesar de voce ter %s anos, voce e emancipado e pode dirigir.\n", nome, idade);
        } else {
            System.out.printf("%s voce nao pode dirigir.", nome);
        }*/
        if ((idade >= 18) || (idade >= 16 && isEmancipated)) {
            System.out.printf("%s voce tem esta apto para dirigir.\n", nome);
        } else {
            System.out.printf("%s voce ainda nao pode dirigir.", nome);
        }
        System.out.println("Fim da execucao");
    }
}
