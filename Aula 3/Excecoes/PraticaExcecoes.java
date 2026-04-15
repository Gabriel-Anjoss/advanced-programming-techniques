import java.util.Scanner;

public class PraticaExcecoes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número: ");
            int numero1 = scanner.nextInt();

            System.out.print("Digite o segundo número: ");
            int numero2 = scanner.nextInt();

            int soma = numero1 + numero2;
            int subtracao = numero1 - numero2;
            int multiplicacao = numero1 * numero2;
            int divisao = numero1 / numero2;

            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Soma: " + soma);
            System.out.println("Subtração: " + subtracao);
            System.out.println("Multiplicação: " + multiplicacao);
            System.out.println("Divisão: " + divisao);

        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero não é permitida.");

        } catch (Exception e) {
            System.out.println("Erro: Entrada inválida. Digite apenas números.");

        } finally {
            scanner.close();
            System.out.println("Scanner fechado. Programa finalizado.");
        }
    }
}