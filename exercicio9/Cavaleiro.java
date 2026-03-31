public class Cavaleiro extends Unidade {

    @Override
    public void mover() {
        System.out.println("Cavaleiro move 3 casas.");
    }

    @Override
    public void atacar() {
        System.out.println("Cavaleiro ataca corpo a corpo.");
    }
}
