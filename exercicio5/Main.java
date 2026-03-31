import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Item> mercado = new ArrayList<>();

        mercado.add(new Item("Arroz", 5.99));
        mercado.add(new Item("Feijão", 7.49));
        mercado.add(new Item("Leite", 4.29));
        mercado.add(new Item("Pão", 3.50));
        mercado.add(new Item("Manteiga", 9.90));

        for (Item item : mercado) {
            System.out.println(item);
        }
    }
}
