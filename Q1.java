import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] consumo = new int[n];
        for (int i = 0; i < n; i++) consumo[i] = sc.nextInt();
        
        exibirRelatorioConsumo(consumo);
    }

    public static void exibirRelatorioConsumo(int[] vet) {
         // Consumo total:
        int total = 0;
        for (int c : vet) total += c;
        
        // Consumo médio:
        double media = (double) total / vet.length; 
        int acima = 0;
        // Acima da média:
        for (int c : vet) if (c > media) acima++;

        System.out.println("Consumo total: " + total);
        System.out.printf("Consumo medio: %.2f\n", media);
        System.out.println("Dias acima da media: " + acima);
    }
}