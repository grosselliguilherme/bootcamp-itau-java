/*Crie uma hierarquia de classes que definam os tipos de usuários de um sistema, use os seguintes requisitos:
- Classe Gerente que terá os atributos: Nome, Email, Senha e um atributo que informa se ele é administrador, esse último deve ser sempre verdadeiro;
- Classe Vendedor que terá os seguintes atributos: Nome, Email, Senha, Quantidade de vendas e um atributo que informa se ele é administrador, esse útimo deve ser sempre falso;
- Classe Atendente que terá os seguintes atributos: Nome, Email, Senha, Valor em caixa e um atributo que informa se ele é administrador, esse ultimo deve ser sempre falso.
Cada classe deve ter seus respectivos getters e setters ( para atributos que façam sentido ter) e as classes devem ter os seguintes métodos
- A classe Gerente deve ter os métodos Gerar relatório financeiro, Consultar vendas, Realizar login, Realizar logff, alterar dados, alterar senha;
- A classe Vendedor deve ter os métodos Realizar venda ( incrementar o número de vendas quando acionado), Consultar vendas, Realizar login, Realizar logoff, alterar dados, alterar senha;
- A classe Atendente deve ter os métodos Receber pagamentos (onde o método recebe um valor que deve ser incrementado no valor em caixa), Fechar o caixa, Realizar Login, Realizar logoff, alterar dados e alterar senha; */
public class Exercicio402 {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Maria", "maria@mail.com", "123");
        Vendedor vendedor = new Vendedor("Joao", "joao@mail.com", "456", 0);
        Atendente atendente = new Atendente("Ana", "ana@mail.com", "789", 0);

        System.out.printf(gerente.getNome() + ", " + gerente.getEmail() + ", " + gerente.isAdmin() + "\n");
        System.out.printf(vendedor.getNome() + ", " + vendedor.getEmail() + ", " + vendedor.isAdmin() + "\n");
        System.out.printf(atendente.getNome() + ", " + atendente.getEmail() + ", " + atendente.isAdmin() + "\n");

        gerente.realizaLogin();
        vendedor.realizaLogin();
        atendente.realizaLogin();

        vendedor.realizarVenda();
        vendedor.realizarVenda();
        vendedor.realizarVenda();
        vendedor.consultaVendas();

        atendente.receberPagamento(75);
        atendente.receberPagamento(200);
        atendente.receberPagamento(150);        

        gerente.consultaVendas(vendedor);
        gerente.gerarRelatorio(vendedor,atendente);
        atendente.fecharCaixa();

        gerente.realizaLogoff();
        vendedor.realizaLogoff();
        atendente.realizaLogoff();

        gerente.alteraDados("Marquinhos", "marquinhos@mail.com");
        gerente.alteraSenha("321");
        System.out.printf(gerente.getNome() + ", " + gerente.getEmail());
    }
}