public class Gerente extends Colaborador {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public void gerarRelatorio(Vendedor vendedor, Atendente atendente) {
        System.out.print("Relatório financeiro: \nVendas de ");
        consultaVendas(vendedor);
        System.out.println("Caixa de " + atendente.getNome() + ": R$ " + atendente.getValorCaixa());
        System.out.println("==================");
    }

    public void consultaVendas(Vendedor vendedor) {
        System.out.println(vendedor.getNome() + ": " + vendedor.getQtdVendas() + " vendas");
    }
}
