import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char continuar;

        do {
            System.out.print("Digite o primeiro numero: ");
            double numero1 = scanner.nextDouble();

            System.out.print("Digite o segundo numero: ");
            double numero2 = scanner.nextDouble();

            System.out.print("Digite a operacao (+ - * /): ");
            char operacao = scanner.next().charAt(0);

            double resultado = 0;
            boolean operacaoValida = true;

            if (operacao == '+') {
                resultado = numero1 + numero2;
            } else if (operacao == '-') {
                resultado = numero1 - numero2;
            } else if (operacao == '*') {
                resultado = numero1 * numero2;
            } else if (operacao == '/') {
                if (numero2 == 0) {
                    System.out.println("Erro: divisao por zero.");
                    operacaoValida = false;
                } else {
                    resultado = numero1 / numero2;
                }
            } else {
                System.out.println("Erro: operacao invalida.");
                operacaoValida = false;
            }

            if (operacaoValida) {
                System.out.println("Resultado: " + resultado);
            }

            System.out.print("Deseja continuar? (s/n): ");
            continuar = scanner.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        scanner.close();
    }
}
