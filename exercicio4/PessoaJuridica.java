public class PessoaJuridica extends Contribuinte {

    public PessoaJuridica(double rendaBruta) {
        super(rendaBruta);
    }

    @Override
    public double calcularImposto() {
        return rendaBruta * 0.10;
    }
}
