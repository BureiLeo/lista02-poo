public class Arqueiro extends Unidade {

    @Override
    public void mover() {
        System.out.println("Arqueiro move 1 casa.");
    }

    @Override
    public void atacar() {
        System.out.println("Arqueiro ataca à distância.");
    }
}
