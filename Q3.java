import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] precos = new double[n];
        for (int i = 0; i < n; i++) precos[i] = sc.nextDouble();
        int percentual = sc.nextInt();
        
        processarReajuste(precos, percentual);
    }

    public static void processarReajuste(double[] precos, int p) {
        double totalAntes = 0, totalDepois = 0;
        System.out.println("Novos precos:");
        for (double preco : precos) {
            totalAntes += preco; // total antes
            double novo = preco * (1 + p / 100.0); // Novo preço
            totalDepois += novo; // total depois
            System.out.printf("%.2f ", novo);
        }
        System.out.printf("\nTotal antes do reajuste: %.2f\n", totalAntes);
        System.out.printf("Total depois do reajuste: %.2f\n", totalDepois);
    }
}