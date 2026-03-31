public class Main {
    public static void main(String[] args) {
        Operacao soma = new Soma();
        Operacao divisao = new Divisao();
        Operacao exponenciacao = new Exponenciacao();

        System.out.println("Soma: " + soma.executar(10, 5));
        System.out.println("Divisão: " + divisao.executar(10, 5));
        System.out.println("Exponenciação: " + exponenciacao.executar(2, 10));
    }
}
