import Lista.Lista;
import modelo.Produto;

public class Main {
    public static void main(String[] args) {
        // Inicializa a sua lista dupla
        Lista minhaLista = new Lista();

        System.out.println("--- INSERINDO PRODUTOS ---");
        minhaLista.inserir(new Produto(1, "Notebook", 3500.00f));
        minhaLista.inserir(new Produto(2, "Mouse", 120.50f));
        minhaLista.inserir(new Produto(3, "Teclado", 250.00f));
        System.out.println("3 produtos inseridos com sucesso!\n");

        System.out.println("--- PESQUISANDO PRODUTO ---");
        int idBusca = 2;
        Produto produtoEncontrado = minhaLista.pesquisar(idBusca);

        if (produtoEncontrado != null) {
            System.out.println("Produto encontrado: " + produtoEncontrado.toString());
        } else {
            System.out.println("Produto com ID " + idBusca + " não encontrado.");
        }
        System.out.println();

        System.out.println("--- REMOVENDO PRODUTO ---");
        int idRemover = 2;
        boolean foiRemovido = minhaLista.remover(idRemover);

        if (foiRemovido) {
            System.out.println("Produto com ID " + idRemover + " removido com sucesso!");
        } else {
            System.out.println("Falha ao remover: Produto com ID " + idRemover + " não existe na lista.");
        }
        System.out.println();

        System.out.println("--- CONFIRMANDO REMOÇÃO ---");
        Produto confirmacao = minhaLista.pesquisar(idRemover);

        if (confirmacao == null) {
            System.out.println("Confirmado: O produto com ID " + idRemover + " não está mais na lista.");
        } else {
            System.out.println("Ops, o produto ainda está lá: " + confirmacao.toString());
        }
    }
}