import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Verificador de Palíndromo ===");
        System.out.print("Digite uma palavra ou frase: ");
        String input = scanner.nextLine();

        // Remove espaços e caracteres especiais, e converte para minúsculas
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Cria a string invertida
        String reversed = new StringBuilder(cleaned).reverse().toString();

        // Verifica se é palíndromo
        if (cleaned.equals(reversed)) {
            System.out.println("✅ É um palíndromo!");
        } else {
            System.out.println("❌ Não é um palíndromo.");
        }

        scanner.close();
    }
}
