import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        int[][] mat = new int[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) mat[i][j] = sc.nextInt();
        
        calcularPatrimonio(mat);
    }

    public static void calcularPatrimonio(int[][] mat) {
        int maior = Integer.MIN_VALUE;
        for (int i = 0; i < mat.length; i++) {
            int somaLinha = 0;
            for (int j = 0; j < mat[i].length; j++) somaLinha += mat[i][j];
            System.out.println("Soma da linha " + i + ": " + somaLinha);
            if (somaLinha > maior) maior = somaLinha;
        }
        System.out.println("Maior soma: " + maior);
    }
}