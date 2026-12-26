public class Ingresso {
    public enum Idioma {
        DUBLADO, LEGENDADO
    }

    protected double valor;
    protected String nomeFilme;
    protected Idioma idioma;

    public Ingresso(double valor, String nomeFilme, Idioma idioma) {
        setValor(valor);
        this.nomeFilme = nomeFilme;
        this.idioma = idioma;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setNomeFilme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public double valorFinal() {
        return valor;
    }
}