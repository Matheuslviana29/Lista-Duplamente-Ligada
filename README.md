# Lista Duplamente Ligada

Este é um projeto simples desenvolvido em aula para praticar o conceito de listas duplamente ligadas na linguagem Java. 

O programa gerencia uma lista de produtos, onde cada nó da lista aponta para o elemento anterior e para o próximo. Isso permite navegar na estrutura nos dois sentidos.

## O que o projeto faz

Através da classe principal (`Main`), o código demonstra as seguintes operações básicas:

- Inserção de novos produtos na lista (exemplo: Notebook, Mouse e Teclado).
- Pesquisa de um produto específico através do seu ID.
- Remoção de um produto da lista.
- Validação para confirmar se o produto foi realmente removido.

## Estrutura do Código

- `Lista`: Contém a lógica de funcionamento da lista duplamente ligada (os métodos para inserir, pesquisar e remover).
- `Produto`: É a classe que representa o modelo de dado que estamos guardando na lista, contendo ID, nome e preço.
- `Main`: Arquivo onde executamos e testamos as funcionalidades que foram criadas.

## Como rodar

Como se trata de um projeto Java padrão, basta ter o Java instalado e rodar a classe `Main.java` na sua IDE de preferência (como IntelliJ, Eclipse ou VS Code) ou diretamente via linha de comando.
