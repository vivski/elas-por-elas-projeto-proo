public abstract class Usuaria {

    private String nome;
    private String email;
    private String senha;
    private boolean verificada;

    public Usuaria(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.verificada = false;
    }

    public boolean login(String email, String senha) {
        if (!verificada) {
            System.out.println("Conta ainda não verificada pela administração.");
            return false;
        }
        return this.email.equals(email) && this.senha.equals(senha);
    }

    public void verificar() {
        this.verificada = true;
    }

    public String getNome() {
        return nome;
    }

    public boolean isVerificada() {
        return verificada;
    }
}
