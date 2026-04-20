import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] prod = new int[n];
        for (int i = 0; i < n; i++) prod[i] = sc.nextInt();
        
        analisarProducao(prod);
    }

    public static void analisarProducao(int[] vet) {
        int maior = vet[0], menor = vet[0], maiorCresc = 0;
        for (int i = 0; i < vet.length; i++) {
            if (vet[i] > maior) maior = vet[i];
            if (vet[i] < menor) menor = vet[i];
            if (i > 0) {
                int cresc = vet[i] - vet[i-1];
                if (cresc > maiorCresc) maiorCresc = cresc;
            }
        }
        System.out.println("Maior producao: " + maior);
        System.out.println("Menor producao: " + menor);
        System.out.println("Maior crescimento consecutivo: " + maiorCresc);
    }
}