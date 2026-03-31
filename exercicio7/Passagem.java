public class Passagem {
    protected double precoBase;

    public Passagem(double precoBase) {
        this.precoBase = precoBase;
    }

    public double calcularPrecoFinal() {
        return precoBase;
    }
}
