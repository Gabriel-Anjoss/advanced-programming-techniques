// Superclasse 
class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void exibirDados() {
        System.out.print("Veículo: " + marca + " " + modelo + " (" + ano + ")");
    }
}

// Subclasse Carro
class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int ano, int portas) {
        super(marca, modelo, ano);
        this.portas = portas;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println(" | Portas: " + portas);
    }
}

// Subclasse Moto
class Moto extends Veiculo {
    private String tipoGuidao;

    public Moto(String marca, String modelo, int ano, String tipoGuidao) {
        super(marca, modelo, ano);
        this.tipoGuidao = tipoGuidao;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println(" | Guidão: " + tipoGuidao);
    }
}