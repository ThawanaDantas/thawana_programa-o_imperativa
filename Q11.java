import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] mat = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) mat[i][j] = sc.nextInt();
        
        exibirTransposta(mat);
    }

    public static void exibirTransposta(int[][] mat) {
        int L = mat.length, C = mat[0].length;
        System.out.println("Matriz transposta:");
        for (int j = 0; j < C; j++) {
            for (int i = 0; i < L; i++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}