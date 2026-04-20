import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) mat[i][j] = sc.nextInt();
        
        validarConsistencia(mat);
    }

    public static void validarConsistencia(int[][] mat) {
        int n = mat.length, somaRef = 0, erros = 0;
        for (int j = 0; j < n; j++) somaRef += mat[0][j];

        for (int i = 1; i < n; i++) {
            int s = 0; for (int val : mat[i]) s += val;
            if (s != somaRef) erros++;
        }
        for (int j = 0; j < n; j++) {
            int s = 0; for (int i = 0; i < n; i++) s += mat[i][j];
            if (s != somaRef) erros++;
        }
        int d1 = 0, d2 = 0;
        for (int i = 0; i < n; i++) { d1 += mat[i][i]; d2 += mat[i][n-1-i]; }
        if (d1 != somaRef) erros++;
        if (d2 != somaRef) erros++;

        if (erros == 0) {
            System.out.println("Matriz consistente: sim");
            System.out.println("Valor comum das somas: " + somaRef);
        } else {
            System.out.println("Matriz consistente: nao");
            System.out.println("Quantidade de estruturas com soma diferente da primeira linha: " + erros);
        }
    }
}