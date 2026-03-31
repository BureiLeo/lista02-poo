public class RedeSocial {
    protected String usuario;

    public RedeSocial(String usuario) {
        this.usuario = usuario;
    }

    public void postar(String mensagem) {
        System.out.println("Postando: " + mensagem);
    }
}
