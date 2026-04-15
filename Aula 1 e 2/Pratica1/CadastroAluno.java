public class CadastroAluno {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno();

        aluno1.setNome("Ana");
        aluno1.setNota(8.5);

        aluno1.exibirInformacoes();
        aluno1.verificarAprovacao();
    }
}

// =========================
// CLASSE ALUNO
class Aluno {

    private String nome;
    private double nota;

    public void setNome(String novoNome) {
        nome = novoNome;
    }

    public void setNota(double novaNota) {
        if (novaNota >= 0 && novaNota <= 10) {
            nota = novaNota;
        } else {
            System.out.println("Nota inválida!");
        }
    }

    public String getNome() {
        return nome;
    }

    public double getNota() {
        return nota;
    }

    public void exibirInformacoes() {
        System.out.println("Aluno: " + nome);
        System.out.println("Nota: " + nota);
    }

    // DESAFIO
    public void verificarAprovacao() {
        if (nota >= 6) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }
}