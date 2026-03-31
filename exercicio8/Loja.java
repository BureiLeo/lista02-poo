public class Loja {
    private MetodoPagamento metodoPagamento;

    public Loja(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public void finalizarCompra(double valor) {
        System.out.println("Finalizando compra...");
        metodoPagamento.processar(valor);
        System.out.println("Compra concluída!");
    }
}
