import java.util.Scanner;

public class Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] m = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) m[i][j] = sc.nextInt();
        
        encontrarMaioresBlocos(m);
    }

    public static void encontrarMaioresBlocos(int[][] mat) {
        int maxL = Integer.MIN_VALUE, idxL = 0, maxC = Integer.MIN_VALUE, idxC = 0;

        for (int i = 0; i < mat.length; i++) {
            int soma = kadane(mat[i]);
            if (soma > maxL) { maxL = soma; idxL = i; }
        }
        for (int j = 0; j < mat[0].length; j++) {
            int[] col = new int[mat.length];
            for (int i = 0; i < mat.length; i++) col[i] = mat[i][j];
            int soma = kadane(col);
            if (soma > maxC) { maxC = soma; idxC = j; }
        }
        System.out.println("Maior soma contigua em linha " + maxL);
        System.out.println("Linha da maior soma contigua: " + idxL);
        System.out.println("Maior soma contigua em coluna: " + maxC);
        System.out.println("Coluna da maior soma contigua: " + idxC);
    }

    private static int kadane(int[] a) {
        int max = a[0], atual = a[0];
        for (int i = 1; i < a.length; i++) {
            atual = Math.max(a[i], atual + a[i]);
            max = Math.max(max, atual);
        }
        return max;
    }
}