import java.util.ArrayList;

public class TesteLocadora {
    public static void main(String[] args) {
        // Criando um array (ou lista) de veículos 
        ArrayList<Veiculo> frota = new ArrayList<>();
        
        frota.add(new Carro("Toyota", "Corolla", 2024, 4));
        frota.add(new Moto("Honda", "CB 500", 2023, "Esportivo"));

        // Exibindo dados usando polimorfismo 
        for (Veiculo v : frota) {
            v.exibirDados(); 
        }
    }
}