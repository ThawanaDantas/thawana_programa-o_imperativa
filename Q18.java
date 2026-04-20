import java.util.Scanner;

public class Q18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] mat = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) mat[i][j] = sc.nextInt();
        
        localizarPicos(mat);
    }

    public static void localizarPicos(int[][] m) {
        int picos = 0, maxVal = Integer.MIN_VALUE, rI = 0, rJ = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                if (ehPico(m, i, j)) { 
                    picos++; 
                    if (m[i][j] > maxVal) { maxVal = m[i][j]; rI = i; rJ = j; }
                }
            }
        }
        System.out.println("Quantidade de pontos de pico: " + picos);
        System.out.println("Posicao do maior ponto de pico: " + rI + rJ);
        System.out.println("Valor do maior ponto de pico: " + maxVal);
    }

    private static boolean ehPico(int[][] m, int i, int j) {
        int v = m[i][j];
        if (i > 0 && v <= m[i-1][j]) return false;
        if (i < m.length - 1 && v <= m[i+1][j]) return false;
        if (j > 0 && v <= m[i][j-1]) return false;
        if (j < m[0].length - 1 && v <= m[i][j+1]) return false;
        return true;
    }
}