import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        /*System.out.println("Quanto é 2 + 2?");
        var result = scanner.nextInt();
        var isRight = result == 4;
        var isWrong = result != 4;
        System.out.printf("O resultado é 4, você acertou? (%s)\n", result == 4);
        System.out.printf("O resultado é 4, você acertou? (%s)\n", isRight);
        System.out.printf("O resultado é 4, você acertou? (%s)\n", !isWrong);*/

        System.out.println("Quantos anos voce tem?");
        var age = scanner.nextInt();
        System.out.println("Voce é emancipado?");
        var isEmancipated = scanner.nextBoolean();
        var canDrive = age > 17 || (isEmancipated && age >= 16);
        System.out.printf("Voce pode dirigir? (%s)\n", canDrive);
    }
}
