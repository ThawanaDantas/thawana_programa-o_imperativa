import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) dist[i][j] = sc.nextInt();
        
        validarLogistica(dist);
    }

    public static void validarLogistica(int[][] mat) {
        boolean zeros = true;
        int maiorVal = -1, mI = 0, mJ = 0, minSoma = Integer.MAX_VALUE, linIdx = 0;

        for (int i = 0; i < mat.length; i++) {
            int somaLinha = 0;
            for (int j = 0; j < mat.length; j++) {
                if (i == j && mat[i][j] != 0) zeros = false;
                if (i != j && mat[i][j] > maiorVal) {
                    maiorVal = mat[i][j]; mI = i; mJ = j;
                }
                somaLinha += mat[i][j];
            }
            if (somaLinha < minSoma) { minSoma = somaLinha; linIdx = i; }
        }
        System.out.println("Diagonal principal com zeros: " + (zeros ? "sim" : "nao"));
        System.out.println("Maior valor fora da diagonal: " + maiorVal + " (" + mI + "," + mJ + ")");
        System.out.println("Linha com menor soma: " + linIdx);
    }
}