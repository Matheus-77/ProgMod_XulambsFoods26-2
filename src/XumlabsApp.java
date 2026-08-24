import java.util.List;

public class XumlabsApp {

    static List<Pizza> pizzas;

    private void cabecalho(){
        IO.println("XULAMBS PIZZA v0.1");
        IO.println("==================");
    }

    private void pizza(){

    }

    private void criarPizza() {
        cabecalho();
        IO.println();
    }

    private void comprarPizza() {
        cabecalho();
        IO.println("Comprando uma pizza:");
        int adicionais = escolherIngredientes();
        Pizza novaPizza = new Pizza(adicionais);
        mostrarNota(novaPizza);
        pizzas.add(novaPizza);
    }

    private void mostrarPizzas(){
        cabecalho();
        for(Pizza pizza : pizzas)
        for (int i = 0; i < pizzas.size(); i++)     
            mostrarNota(pizza);
        IO.println();
    }

    int escolherIngredientes(){
        return Integer.parseInt(IO.readln("Quantos adicionais?"));
    }

    private void mostrarNota(Pizza novPizza){
        IO.println("#######################");
        IO.println(novPizza.gerarCupom());
        IO.println("#######################");
    }

    private int menuPrincipal() {
        cabecalho();
        IO.println("1 - Comprar uma pizza");
        IO.println("2 - Ver pizzas vendidas");
        IO.println("0 - Finalizar");

        return Integer.parseInt(IO.readln("Digite sua opção: "));
    }

    void main() {
        int opcao;
        do {
            opcao = menuPrincipal();
            switch (opcao) {
                case 1 -> comprarPizza();
                case 2 -> mostrarPizzas();
                case 0 -> IO.println("Encerrando!!");
                default -> IO.println("Opção inválida.");
            }
        } while (opcao == 0);
    }
}
