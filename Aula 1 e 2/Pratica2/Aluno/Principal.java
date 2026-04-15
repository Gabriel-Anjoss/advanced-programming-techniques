public class Principal {

    public static void main(String[] args) {

        Aluno aluno = new Aluno("Fabiana", "123.456.789-00", "ADS2025");

        aluno.exibirDados();
        aluno.estudar();
    }
}

// ==================
// SUPERCLASSE PESSOA
class Pessoa {

    String nome;
    String cpf;

    // Construtor
    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // Método herdado
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }
}

// =========================
// SUBCLASSE ALUNO
class Aluno extends Pessoa {

    String matricula;

    // Construtor com super
    public Aluno(String nome, String cpf, String matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    // Sobrescrita do método
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Matrícula: " + matricula);
    }

    public void estudar() {
        System.out.println(nome + " está estudando.");
    }
}