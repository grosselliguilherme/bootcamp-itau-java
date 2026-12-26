public class Colaborador {
    protected String nome;
    protected String email;
    protected String senha;
    private boolean admin;

    protected Colaborador(String nome, String email, String senha, boolean admin) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.admin = admin;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void realizaLogin() {
        System.out.println(nome + " entrou no sistema");
    };

    public void realizaLogoff() {
        System.out.println(nome + " saiu do sistema");
    };

    public void alteraDados(String nome, String email) {
        setNome(nome);
        setEmail(email);
        System.out.println("Alguns dados foram alterados");
    };

    public void alteraSenha(String novaSenha) {
        setSenha(novaSenha);
        System.out.println("A senha foi alterada");
    };
}
