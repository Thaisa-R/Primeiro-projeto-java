import java.util.Scanner;
import java.math.BigDecimal;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        // Instância da classe de lógica
        CalculadoraFinanceira calc = new CalculadoraFinanceira();

        System.out.println("--- Sistema Bancário - Simulador de Juros ---");

        // Abertura e fechamento do Scanner automática ao terminar
        try (Scanner leitor = new Scanner(System.in)) {

            System.out.print("Digite o capital inicial (R$): ");
            double principal = leitor.nextDouble();

            System.out.print("Digite a taxa de juros mensal (ex: 0,05 para 5%): ");
            double taxa = leitor.nextDouble();

            System.out.print("Digite o período em meses: ");
            int meses = leitor.nextInt();

            // Chamada do método da outra classe
            BigDecimal resultado = calc.calcularJurosCompostos(principal, taxa, meses);

            System.out.println("\n[PROCESSAMENTO CONCLUÍDO]");
            System.out.printf("O montante final calculado é: R$ %,.2f%n", resultado);

        } catch (InputMismatchException e) {
            System.err.println("Erro: Entrada inválida. Por favor, use números (ex: 1500,50).");
        }
    }
}