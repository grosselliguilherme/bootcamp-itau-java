public class Atendente extends Colaborador {
    protected double valorCaixa;
    
    public Atendente(String nome, String email, String senha, double valorCaixa) {
        super(nome, email, senha, false);
        this.valorCaixa = valorCaixa;
    }

    public double getValorCaixa() {
        return valorCaixa;
    }

    public void receberPagamento(double valor) {
        this.valorCaixa += valor;
    }

    public void fecharCaixa() {
        System.out.println("Caixa fechado com R$ " + valorCaixa);
        this.valorCaixa = 0;
    }

}
