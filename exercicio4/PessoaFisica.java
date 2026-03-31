public class PessoaFisica extends Contribuinte {

    public PessoaFisica(double rendaBruta) {
        super(rendaBruta);
    }

    @Override
    public double calcularImposto() {
        return rendaBruta * 0.15;
    }
}
