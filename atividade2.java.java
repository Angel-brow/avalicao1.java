import java.util.Scanner; // Importa a classe Scanner para ler a entrada do usuário

public class ConversorTemperatura {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner

        System.out.print("Digite a temperatura em graus Celsius: "); // Solicita a entrada do usuário
        double celsius = scanner.nextDouble(); // Lê o valor digitado pelo usuário e armazena em 'celsius'

        // Calcula a temperatura em Fahrenheit
        // Fórmula: (°C × 9/5) + 32
        double fahrenheit = (celsius * 9.0/5.0) + 32;

        // Calcula a temperatura em Kelvin
        // Fórmula: °C + 273.15
        double kelvin = celsius + 273.15;

        // Exibe os resultados formatados na tela
        // %s: Placeholder para texto. \u00B0: Símbolo de grau.
        // %.1f: Placeholder para um número decimal com uma casa decimal.
        System.out.printf("Temperatura em Celsius: %.1f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);

        scanner.close(); // Fecha o objeto Scanner para liberar recursos
    }
}