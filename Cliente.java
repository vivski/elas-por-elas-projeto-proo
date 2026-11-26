public class Cliente extends Usuaria {

    private String contatoConfianca;

    public Cliente(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public void setContatoConfianca(String contato) {
        this.contatoConfianca = contato;
    }

    public String getContatoConfianca() {
        return contatoConfianca;
    }
}
