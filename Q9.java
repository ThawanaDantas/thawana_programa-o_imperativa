import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) mat[i][j] = sc.nextInt();
        
        somarDiagonais(mat);
    }

    public static void somarDiagonais(int[][] mat) {
        int n = mat.length;
        int sp = 0, ss = 0;
        for (int i = 0; i < n; i++) {
            sp += mat[i][i];
            ss += mat[i][n-1-i];
        }
        int total = sp + ss;
        if (n % 2 != 0) total -= mat[n/2][n/2];
        
        System.out.println("Soma da diagonal principal: " + sp);
        System.out.println("Soma da diagonal secundaria: " + ss);
        System.out.println("Soma total das diagonais sem repetir o centro: " + total);
    }
}