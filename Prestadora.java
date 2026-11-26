public class Prestadora extends Usuaria {

    private String categoria;
    private double preco;

    public Prestadora(String nome, String email, String senha, String categoria, double preco) {
        super(nome, email, senha);
        this.categoria = categoria;
        this.preco = preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPreco() {
        return preco;
    }
}
