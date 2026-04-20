import java.util.Scanner;

public class Q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] fluxo = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) fluxo[i][j] = sc.nextInt();
        
        analisarFluxo(fluxo);
    }

    public static void analisarFluxo(int[][] mat) {
        int n = mat.length;
        int[] s = new int[n], c = new int[n];
        boolean sim = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                s[i] += mat[i][j];
                c[j] += mat[i][j];
                if (mat[i][j] != mat[j][i]) sim = false;
            }
        }
        int maxDif = -1, term = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("Saidas do terminal " + i + ": " + s[i]);
            System.out.println("Chegadas no terminal " + i + ": " + c[i]);
            int d = Math.abs(s[i] - c[i]);
            if (d > maxDif) { maxDif = d; term = i; }
        }
        System.out.println("Terminal com maior diferenca absoluta entre saidas e chegadas: " + term);
        System.out.println("Matriz simetrica: " + (sim ? "sim" : "nao"));
    }
}