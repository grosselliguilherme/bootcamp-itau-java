//import java.util.Scanner;

public class App {
    public static void main(String[] args) {
       //var scanner = new Scanner(System.in);
       var male = new Person("Joao");
       male.IncAge();
       male.IncAge();
       var female = new Person("Maria");
       System.out.println("Male name: " + male.getName() + ", age: " + male.getAge());
       System.out.println("Female name: " + female.getName() + ", age: " + female.getAge());
    }
}
