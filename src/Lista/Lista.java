package Lista;

import modelo.Produto;

public class Lista {
    private No inicio, atual, aux;

    public boolean vazia(){
        return inicio == null;
    }

    public void inserir(Produto produto){
        if(vazia()){
            inicio = new No(produto);
            aux = inicio;
        }else {
            atual = new No(produto);
            aux.setProx(atual);
            atual.setAnt(aux);
            aux = atual;

        }
    }

    public Produto pesquisar(int id) {
        No atual = inicio; // Começa a busca pelo primeiro nó

        while (atual != null) {
            // Se o ID do produto no nó atual for igual ao buscado, retorna o produto
            if (atual.getProduto().getId() == id) {
                return atual.getProduto();
            }
            atual = atual.getProx(); // Vai para o próximo nó
        }

        return null; // Se rodou toda a lista e não achou, retorna nulo
    }

    public boolean remover(int id) {
        No noAtual = inicio;

        // Passo 1: Procurar o nó que contém o ID
        while (noAtual != null && noAtual.getProduto().getId() != id) {
            noAtual = noAtual.getProx();
        }

        // Se chegou ao fim e não achou (ou se a lista estiver vazia)
        if (noAtual == null) {
            return false;
        }

        // Passo 2: O nó foi encontrado. Agora vamos removê-lo.

        // Cenário A: O nó a ser removido é o primeiro da lista
        if (noAtual == inicio) {
            inicio = noAtual.getProx(); // O início passa a ser o segundo nó
            if (inicio != null) {
                inicio.setAnt(null); // Como agora é o primeiro, não tem anterior
            } else {
                aux = null; // Se a lista só tinha 1 elemento e foi removido, a lista zerou
            }
        }
        // Cenário B: O nó a ser removido é o último da lista (você chamou de 'aux')
        else if (noAtual == aux) {
            aux = noAtual.getAnt(); // O último passa a ser o penúltimo
            aux.setProx(null); // O novo último aponta para null no próximo
        }
        // Cenário C: O nó está no meio da lista
        else {
            // O PRÓXIMO do nó ANTERIOR vai apontar para o PRÓXIMO do atual
            noAtual.getAnt().setProx(noAtual.getProx());
            // O ANTERIOR do nó PRÓXIMO vai apontar para o ANTERIOR do atual
            noAtual.getProx().setAnt(noAtual.getAnt());
        }

        return true; // Produto removido com sucesso
    }
}
