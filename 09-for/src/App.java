import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        /*for (;;){ //;; fica rodando até parar
            System.out.println("Digite um nome:");
            var name = scanner.next();
            if (name.equalsIgnoreCase("exit")) break;
            System.out.println(name);
        }*/
        for(var i = 0; i<= 100; i++){
            /*if(i==100){
                System.out.println("Fim da execucao");
                break;
            }*/
            if (i % 2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }
}
