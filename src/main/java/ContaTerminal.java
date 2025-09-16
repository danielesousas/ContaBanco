import java.util.Scanner;

public class ContaTerminal {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome.");
        String nome = scanner.nextLine();

        System.out.println("Por favor, digite sua agência.");
        int agencia = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Insira seu número de conta");
        String conta = scanner.nextLine();

        System.out.println("Insira seu saldo.");
        double saldo = scanner.nextDouble();

        String saldoFormatado = String.format("%.2f", saldo);

        System.out.println("Obrigado " + nome + " por abrir sua conta conosco. Sua agência é " + agencia + " e a conta é " + conta + " Seu saldo é de: R$ " + saldoFormatado + ".");


    }

}
