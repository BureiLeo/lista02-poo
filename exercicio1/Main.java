public class Main {
    public static void main(String[] args) {
        Instrumento violao = new Violao();
        Instrumento bateria = new Bateria();

        violao.tocar();
        bateria.tocar();
    }
}
