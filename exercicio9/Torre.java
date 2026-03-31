public class Torre extends Unidade {

    @Override
    public void mover() {
        System.out.println("Torre não pode mover.");
    }

    @Override
    public void atacar() {
        System.out.println("Torre ataca com canhão.");
    }
}
