import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(), C = sc.nextInt();
        double[][] notas = new double[L][C];
        for (int i = 0; i < L; i++)
            for (int j = 0; j < C; j++) notas[i][j] = sc.nextDouble();
        
        gerarMedias(notas);
    }

    public static void gerarMedias(double[][] mat) {
        int aprovados = 0;
        // Medias por aluno
        for (int i = 0; i < mat.length; i++) {
            double soma = 0;
            for (int j = 0; j < mat[i].length; j++) soma += mat[i][j];
            double media = soma / mat[i].length;
            if (media >= 7.0) aprovados++;
            System.out.printf("Media do aluno %d: %.2f\n", i, media);
        }
        // Medias por avaliação
        for (int j = 0; j < mat[0].length; j++) {
            double soma = 0;
            for (int i = 0; i < mat.length; i++) soma += mat[i][j];
            System.out.printf("Media da avaliacao %d: %.2f\n", j, (soma / mat.length));
        }
        System.out.println("Quantidade de alunos aprovados: " + aprovados);
    }
}