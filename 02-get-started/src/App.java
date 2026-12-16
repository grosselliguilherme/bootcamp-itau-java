import java.util.Scanner;

public class App {

    private final static String WELCOME_MESSAGE = "Olá, informe o seu nome:";
    public static void main(String[] args) throws Exception {
        //comentário com duas barras
        /*
        comentario grande com mais linhas */
        Scanner scanner = new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        String name = scanner.next();
        System.out.println("Informe sua idade:");
        int age = scanner.nextInt();
        System.out.println("Olá " + name + ", sua idade é " + age + " anos!");
        System.out.printf("Olá %s, sua idade é %s anos!\n", name, age);
    }
}