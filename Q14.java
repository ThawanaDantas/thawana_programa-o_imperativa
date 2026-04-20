import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] fazenda = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) fazenda[i][j] = sc.nextInt();
        
        relatorioFazenda(fazenda);
    }

    public static void relatorioFazenda(int[][] mat) {
        int L = mat.length, C = mat[0].length;
        int maiorL = 0, menorC = 0, maxSomaL = Integer.MIN_VALUE, minSomaC = Integer.MAX_VALUE;
        double somaTotal = 0;

        for (int i = 0; i < L; i++) {
            int somaL = 0;
            for (int j = 0; j < C; j++) {
                somaL += mat[i][j];
                somaTotal += mat[i][j];
            }
            if (somaL > maxSomaL) { maxSomaL = somaL; maiorL = i; }
        for (int j = 0; j < C; j++) {
            int somaC = 0;
            for (int i = 0; i < L; i++) somaC += mat[i][j];
            if (somaC < minSomaC) { minSomaC = somaC; menorC = j; }
        }
        double media = somaTotal / (L * C);
        int acima = 0;
        for (int[] linha : mat) for (int val : linha) if (val > media) acima++;

        System.out.println("Linha com maior soma: " + maiorL);
        System.out.println("Coluna com menor soma: " + menorC);
        System.out.printf("Media geral: %.2f\n", media);
        System.out.println("Quantidade acima da media: " + acima);
    }
}
}