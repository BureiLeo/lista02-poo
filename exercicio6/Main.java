import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Conteudo> catalogo = new ArrayList<>();

        catalogo.add(new Filme("Interestelar"));
        catalogo.add(new Serie("Breaking Bad", 62));
        catalogo.add(new Documentario("Planeta Terra"));

        for (Conteudo c : catalogo) {
            System.out.println(c.getClass().getSimpleName() +
                ": " + c.titulo +
                " | R$ " + c.getPreco());
        }
    }
}
