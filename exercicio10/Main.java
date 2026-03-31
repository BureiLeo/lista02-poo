public class Main {
    public static void main(String[] args) {
        Pasta pasta = new Pasta("Meus Arquivos");

        pasta.adicionar(new Imagem("foto_viagem.jpg", 3.5));
        pasta.adicionar(new Texto("relatorio.txt", 0.2));
        pasta.adicionar(new Video("aula_poo.mp4", 150.0));
        pasta.adicionar(new Imagem("perfil.png", 1.1));
        pasta.adicionar(new Texto("readme.md", 0.05));

        pasta.abrirTodos();
    }
}
