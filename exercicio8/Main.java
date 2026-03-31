public class Main {
    public static void main(String[] args) {
        Loja loja1 = new Loja(new Credito());
        Loja loja2 = new Loja(new Debito());
        Loja loja3 = new Loja(new Criptomoeda());

        loja1.finalizarCompra(200.00);
        System.out.println();
        loja2.finalizarCompra(200.00);
        System.out.println();
        loja3.finalizarCompra(200.00);
    }
}
