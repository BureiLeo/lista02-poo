import java.util.ArrayList;
import java.util.List;

public class Pasta {
    private String nome;
    private List<Arquivo> arquivos;

    public Pasta(String nome) {
        this.nome = nome;
        this.arquivos = new ArrayList<>();
    }

    public void adicionar(Arquivo arquivo) {
        arquivos.add(arquivo);
    }

    public void abrirTodos() {
        System.out.println("Abrindo pasta: " + nome);
        for (Arquivo arquivo : arquivos) {
            arquivo.abrir();
        }
    }
}
