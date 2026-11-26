public class Main {

    public static void main(String[] args) {

        Cliente ana = new Cliente("Ana", "ana@email.com", "123");
        Prestadora maria = new Prestadora("Maria", "maria@email.com", "456", "Elétrica", 150.0);

        System.out.println("Login da Ana: " + ana.login("ana@email.com", "123"));

        ana.verificar();
        maria.verificar();
        System.out.println("Login da Ana: " + ana.login("ana@email.com", "123"));

        ana.setContatoConfianca("Irmã da Ana");

        System.out.println();
        System.out.println(ana.getNome() + " contratou " + maria.getNome()
                + " (" + maria.getCategoria() + ")");

        Pagamento pagamento1 = new Pagamento(maria.getPreco(), new Pix());
        pagamento1.pagar();
        pagamento1.liberarParaPrestadora();

        System.out.println();

        Pagamento pagamento2 = new Pagamento(maria.getPreco(), new Cartao());
        pagamento2.pagar();
        pagamento2.devolverParaCliente();
    }
}
