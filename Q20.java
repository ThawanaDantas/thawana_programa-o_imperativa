import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] temp = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) temp[i][j] = sc.nextInt();
        int k = sc.nextInt();
        
        detectarSequencia(temp, k);
    }

    public static void detectarSequencia(int[][] mat, int k) {
        int maxGeral = 0, linR = 0, iniR = 0, fimR = 0;
        for (int i = 0; i < mat.length; i++) {
            int atual = 0;
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] > k) {
                    atual++;
                    if (atual > maxGeral) {
                        maxGeral = atual; linR = i; fimR = j; iniR = j - atual + 1;
                    }
                } else { atual = 0; }
            }
        }
        System.out.println("Maior sequencia acima de " + k + ": " + maxGeral);
        System.out.println("Linha da sequencia: " + linR);
        System.out.println("Indice inicial: " + iniR);
        System.out.println("Indice final: " + fimR);
    }
}