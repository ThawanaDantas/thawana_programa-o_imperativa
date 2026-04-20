import java.util.Scanner;
import java.util.Arrays;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] tempos = new double[n];
        for (int i = 0; i < n; i++) tempos[i] = sc.nextDouble();
        
        exibirRanking(tempos);
    }

    public static void exibirRanking(double[] tempos) {
        Arrays.sort(tempos);
        System.out.println("Melhor tempo: " + tempos[0]);
        System.out.println("Pior tempo: " + tempos[tempos.length-1]);
        System.out.print("Tres melhores tempos: ");
        for (int i = 0; i < 3 && i < tempos.length; i++) {
            System.out.print(tempos[i] + " ");
        }
    }
}