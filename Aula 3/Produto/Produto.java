public class Produto {
    // Atributos privados para garantir o encapsulamento
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor Padrão
    public Produto() {}

    // Construtor com todos os atributos 
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        setPreco(preco); // Uso do setter para aplicar a validação
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        // Extensão opcional: Validação de preço 
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: Preço não pode ser negativo.");
        }
    }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome + " | Preço: R$" + preco + " | Estoque: " + quantidade);
    }
}