public class MeiaEntrada extends Ingresso {
    public MeiaEntrada(double valor, String nomeFilme, Idioma idioma) {
        super(valor, nomeFilme, idioma);
    }

    @Override
    public double valorFinal() {
        return valor / 2;
    }
}