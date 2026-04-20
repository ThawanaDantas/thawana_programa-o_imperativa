import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] codigos = new int[n];
        for (int i = 0; i < n; i++) codigos[i] = sc.nextInt();
        int x = sc.nextInt();
        
        buscarCodigo(codigos, x);
    }

    public static void buscarCodigo(int[] vet, int alvo) {
        int pos = -1;
        for (int i = 0; i < vet.length; i++) {
            if (vet[i] == alvo) {
                pos = i;
                break;
            }
        }
        if (pos != -1) {
            System.out.println("Codigo encontrado");
            System.out.println("Primeira posicao: " + pos);
        } else {
            System.out.println("Codigo nao encontrado");
        }
    }
}