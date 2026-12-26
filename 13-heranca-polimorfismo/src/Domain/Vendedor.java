package Domain;
public non-sealed class Vendedor extends Empregado{
    private double porcentagem;
    private double qtdVenda;

    public Vendedor(String code, String name, String address, int age, double salary, double porcentagem, double qtdVenda) {
        super(code, name, address, age, salary);
        this.porcentagem = porcentagem;
        this.qtdVenda = qtdVenda;
    }

    @Override
    public String getCode(){
        return "VD" + super.getCode();
    }

    @Override
    public double getFullSalary() {
        return this.salary + ((qtdVenda * porcentagem) / 100);
    }

    public Vendedor() {
    }

    public double getPorcentagem() {
        return porcentagem;
    }

    public void setPorcentagem(double porcentagem) {
        this.porcentagem = porcentagem;
    }

    public double getQtdVenda() {
        return qtdVenda;
    }

    public void setQtdVenda(double qtdVenda) {
        this.qtdVenda = qtdVenda;
    }

}
