public class ContaBancaria {
    private double saldo;
    private final double limiteCheque;
    private double chequeUsado;
    private double taxaPendente;

    public ContaBancaria(double depositoInicial) {
        this.saldo = depositoInicial;
        if (depositoInicial <= 500.00) {
            this.limiteCheque = 50.00;
        } else {
            this.limiteCheque = depositoInicial * 0.5;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteCheque() {
        return limiteCheque;
    }

    public double getChequeUsado() {
        return chequeUsado;
    }

    public double getTaxaPendente() {
        return taxaPendente;
    }

    public void deposito(double valor) {
        double pagamento = chequeUsado;
        if (valor < chequeUsado) {
            pagamento = valor;
        }
        chequeUsado -= pagamento;
        valor -= pagamento;

        double taxa = taxaPendente;
        if (valor < taxaPendente) {
            taxa = valor;
        }
        taxaPendente -= taxa;
        valor -= taxa;

        saldo += valor;
    }

    public void saque(double valor) {
        double total = saldo + limiteCheque - chequeUsado;
        if (valor > total) {
            System.out.println("Saldo insuficiente!");
        } else if (valor <= saldo) {
            saldo -= valor;
        } else {
            double diferenca = valor - saldo;
            saldo = 0;
            chequeUsado += diferenca;
            taxaPendente += diferenca * 0.2;
        }
    }

    public void boleto(double valor) {
        saque(valor);
    }

    public void verificaCheque() {
        if (chequeUsado > 0) {
            System.out.println("Sim, R$" + getChequeUsado());
        } else{
         System.out.println("Não");
        }
    }

}