public class Credito extends MetodoPagamento {

    @Override
    public void processar(double valor) {
        double taxa = valor * 0.05;
        System.out.println("Cobrando R$ " + valor + " no cartão... Taxa de 5%: R$ " + taxa);
    }
}
