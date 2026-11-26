public class Pagamento {

    private double valor;
    private FormaPagamento forma;
    private boolean retido;

    public Pagamento(double valor, FormaPagamento forma) {
        this.valor = valor;
        this.forma = forma;
        this.retido = false;
    }

    public void pagar() {
        forma.pagar(valor);
        retido = true;
        System.out.println("Valor retido até o serviço ser concluído.");
    }

    public void liberarParaPrestadora() {
        if (retido) {
            retido = false;
            System.out.println("Valor repassado para a prestadora.");
        }
    }

    public void devolverParaCliente() {
        if (retido) {
            retido = false;
            System.out.println("Valor devolvido para a cliente.");
        }
    }
}
