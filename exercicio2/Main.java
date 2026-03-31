public class Main {
    public static void main(String[] args) {
        RedeSocial instagram = new Instagram("joao");
        RedeSocial twitter = new Twitter("joao");

        instagram.postar("Foto de viagem!");
        twitter.postar("Olá, Twitter!");
        twitter.postar("a".repeat(281)); // mensagem com mais de 280 caracteres
    }
}
