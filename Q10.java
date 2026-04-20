import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] mat = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) mat[i][j] = sc.nextInt();
        
        analisarEstacionamento(mat);
    }

    public static void analisarEstacionamento(int[][] mat) {
        int L = mat.length, C = mat[0].length;
        int maiorLinha = 0, maiorCol = 0;
        int[] somasL = new int[L], somasC = new int[C];

        for (int i = 0; i < L; i++) {
            for (int j = 0; j < C; j++) {
                somasL[i] += mat[i][j];
                somasC[j] += mat[i][j];
            }
            if (somasL[i] > somasL[maiorLinha]) maiorLinha = i;
        }
        for (int j = 0; j < C; j++) if (somasC[j] > somasC[maiorCol]) maiorCol = j;

        for (int i = 0; i < L; i++) System.out.println("Soma da linha " + i + ": " + somasL[i]);
        for (int j = 0; j < C; j++) System.out.println("Soma da coluna " + j + ": " + somasC[j]);
        System.out.println("Linha com maior soma: " + maiorLinha);
        System.out.println("Coluna com maior soma: " + maiorCol);
    }
}