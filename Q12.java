import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[] linear = new int[L * C];
        for (int i = 0; i < linear.length; i++) linear[i] = sc.nextInt();
        int R = sc.nextInt(), S = sc.nextInt();
        
        reorganizar(linear, R, S);
    }

    public static void reorganizar(int[] dados, int R, int S) {
        if (dados.length != R * S) {
            System.out.println("Reorganizacao impossivel");
        } else {
            System.out.println("Matriz reorganizada:");
            int k = 0;
            for (int i = 0; i < R; i++) {
                for (int j = 0; j < S; j++) {
                    System.out.print(dados[k++] + " ");
                }
                System.out.println();
            }
        }
    }
}