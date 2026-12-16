import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        /*System.out.println("Informe o primeiro numero");
        var value1 = scanner.nextInt();
        /*System.out.println("Informe o segundo numero");
        var value2 = scanner.nextInt();
        System.out.printf("%s + %s = %s\n", value1, value2, value1 + value2);
        /* + = soma
            - = subtracao
            * = multiplicacao
            / = divisao */
        
       //System.out.printf("A raiz quadrada de %s é %s\n", value1, Math.sqrt(value1)); //raiz quadrada
       //System.out.printf("A raiz quadrada de %s é %s\n", value1, Math.pow(value1, 2)); //potencia (valor + qtdd eleva potencia)

       var value = 50;
       System.out.println(value++);
       System.out.println(++value);
       System.out.println(value);
    }
}