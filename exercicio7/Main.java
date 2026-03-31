public class Main {
    public static void main(String[] args) {
        Passagem economica = new Economica(500);
        Passagem executiva = new Executiva(500);
        Passagem primeiraClasse = new PrimeiraClasse(500);

        System.out.println("Econômica: R$ " + economica.calcularPrecoFinal());
        System.out.println("Executiva: R$ " + executiva.calcularPrecoFinal());
        System.out.println("Primeira Classe: R$ " + primeiraClasse.calcularPrecoFinal());
    }
}
