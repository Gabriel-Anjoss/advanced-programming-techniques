class Produto {
    String nome;
    double preco;
    int quantidade;

    void exibirInformacoes() {
        System.out.println("--- Detalhes do Produto ---");
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("---------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        // Criando o objeto da classe Produto
        Produto meuProduto = new Produto();

        // Atribuindo valores aos atributos
        meuProduto.nome = "Notebook Gamer";
        meuProduto.preco = 4500.50;
        meuProduto.quantidade = 10;

        // Chamando o método para exibir as informações
        meuProduto.exibirInformacoes();
    }
}