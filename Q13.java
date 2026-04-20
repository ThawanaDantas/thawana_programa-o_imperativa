import java.util.Scanner;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] img = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) img[i][j] = sc.nextInt();
        int k = sc.nextInt();
        
        analisarImagem(img, k);
    }

    public static void analisarImagem(int[][] mat, int k) {
        double soma = 0;
        int maior = mat[0][0], acima = 0;
        for (int[] linha : mat) {
            for (int val : linha) {
                soma += val;
                if (val > maior) maior = val;
                if (val > k) acima++;
            }
        }
        System.out.printf("Media dos elementos: %.2f\n", (soma / (mat.length * mat[0].length)));
        System.out.println("Maior elemento: " + maior);
        System.out.println("Quantidade acima de " + k + ": " + acima);
    }
}