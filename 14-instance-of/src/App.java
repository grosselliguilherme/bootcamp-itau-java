public class App {
    public static void main(String[] args) {
        Empregado empregado = new Empregado();
        Vendedor vendedor = new Vendedor();

        System.out.println(empregado instanceof Empregado);
        System.out.println(vendedor instanceof Empregado);
        System.out.println(vendedor instanceof Vendedor);
        System.out.println(empregado instanceof Vendedor);    }
}