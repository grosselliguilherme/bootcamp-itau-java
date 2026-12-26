public class Familia extends Ingresso {
    private int numeroPessoas;

    public Familia(double valor, String nomeFilme, Idioma idioma, int numeroPessoas) {
        super(valor, nomeFilme, idioma);
        setNumeroPessoas(numeroPessoas);
    }

    public int getNumeroPessoas() {
        return numeroPessoas;
    }

    public void setNumeroPessoas(int numeroPessoas) {
        this.numeroPessoas = numeroPessoas;
    }

    @Override
    public double valorFinal() {
        double total = valor * numeroPessoas;
        if (numeroPessoas > 3) {
            total = total * 0.95;
        }
        return total;
    }
}