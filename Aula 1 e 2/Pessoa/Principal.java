public class Principal {

    public static void main(String[] args) {

        System.out.println("FUNCIONÁRIO");
        Funcionario f = new Funcionario("Laura", "111.222.333-44", 4200.0);
        f.exibirDados();
        f.trabalhar();

        System.out.println();

        System.out.println("ALUNO");
        Aluno a = new Aluno("Marcos", "555.666.777-88", "TI2024");
        a.exibirDados();
        a.estudar();
    }
}

// ======================
// SUPERCLASSE
class Pessoa {
    String nome;
    String cpf;

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }
}

// =========================
// FUNCIONÁRI
class Funcionario extends Pessoa {

    double salario;

    public Funcionario(String nome, String cpf, double salario) {
        super(nome, cpf);
        this.salario = salario;
    }

    public void trabalhar() {
        System.out.println(nome + " está trabalhando.");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Salário: " + salario);
    }
}

// =========================
// ALUNO
class Aluno extends Pessoa {

    String matricula;

    public Aluno(String nome, String cpf, String matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public void estudar() {
        System.out.println(nome + " está estudando.");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Matrícula: " + matricula);
    }
}