import java.util.Scanner;

public class CalculadoraPinturaSeu4261213181 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constantes
        double altura = 2.70;
        double coberturaPorLitro = 10.0;

        // Entrada
        System.out.print("Digite a medida do lado do quarto (em metros): ");
        double lado = sc.nextDouble();

        // Área das 4 paredes
        // perímetro do quarto × altura
        double areaTotalParedes = (lado * 4) * altura;

        // Desconto de 10% para portas e janelas
        double areaPintura = areaTotalParedes * 0.90;

        // Litros de tinta necessários
        double litrosTinta = areaPintura / coberturaPorLitro;

        // Saída
        System.out.println("\n===== RESULTADO =====");
        System.out.println("Área total das paredes: " + areaTotalParedes + " m²");
        System.out.println("Área para pintura (com desconto): " + areaPintura + " m²");
        System.out.println("Litros de tinta necessários: " + litrosTinta + " litros");

        sc.close();
    }
}