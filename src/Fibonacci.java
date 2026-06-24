import java.util.Scanner;
public class Fibonacci {

    // Versão iterativa
    public static int fibIterativo(int n) {
        if (n <= 1) return n;

        int anterior = 0;
        int atual = 1;

        for (int i = 2; i <= n; i++) {
            int proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        return atual;
    }

    // Versão recursiva
    public static int fibRecursivo(int n) {
        if (n <= 1) return n;
        return fibRecursivo(n - 1) + fibRecursivo(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor: ");
        int n = scanner.nextInt();

        System.out.println("\n--- Iterativo ---");
        for (int i = 0; i <= n; i++) {
            System.out.print(fibIterativo(i));
            if (i < n) System.out.print(", ");
        }

        System.out.println("\n\n--- Recursivo ---");
        for (int i = 0; i <= n; i++) {
            System.out.print(fibRecursivo(i));
            if (i < n) System.out.print(", ");
        }

        System.out.println();
        scanner.close();
    }
}