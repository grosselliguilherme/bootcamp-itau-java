public class Vendedor extends Colaborador {
    protected int qtdVendas;

    public Vendedor(String nome, String email, String senha, int qtdVendas) {
        super(nome, email, senha, false);
        this.qtdVendas = qtdVendas;
    }

    public int getQtdVendas() {
        return qtdVendas;
    }

    public void realizarVenda() {
        this.qtdVendas += 1;
    }

    public void consultaVendas() {
        System.out.println("Quantidade de vendas: " + qtdVendas);
    }

}
