import java.util.Scanner;

public class Refeição {
    
    
    public static double calcularRefeicao(double pesoAlimento, int coposSuco) {
        
        double precoPorQuilo = 20.00;
        double precoPorCopo = 3.00;
        
        
        double valorAlimento = pesoAlimento * precoPorQuilo;
        double valorSuco = coposSuco * precoPorCopo;
        double valorTotal = valorAlimento + valorSuco;
        
        return valorTotal;
    }

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Digite o peso do alimento (em quilos): ");
        double pesoAlimento = scanner.nextDouble();
        
        System.out.print("Digite a quantidade de copos de suco: ");
        int coposSuco = scanner.nextInt();
        
        
        double valor = calcularRefeicao(pesoAlimento, coposSuco);
        
        
        System.out.format("O valor total da refeição é: R$ %.2f\n", valor);
        
        
        scanner.close();
    }
}
