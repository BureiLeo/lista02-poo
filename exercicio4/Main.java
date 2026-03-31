import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Contribuinte> contribuintes = new ArrayList<>();

        contribuintes.add(new PessoaFisica(5000));
        contribuintes.add(new PessoaFisica(8000));
        contribuintes.add(new PessoaJuridica(20000));
        contribuintes.add(new PessoaJuridica(50000));

        double totalImposto = 0;
        for (Contribuinte c : contribuintes) {
            double imposto = c.calcularImposto();
            totalImposto += imposto;
            System.out.println(c.getClass().getSimpleName() +
                " | Renda: R$ " + c.rendaBruta +
                " | Imposto: R$ " + imposto);
        }

        System.out.println("\nTotal arrecadado: R$ " + totalImposto);
    }
}
