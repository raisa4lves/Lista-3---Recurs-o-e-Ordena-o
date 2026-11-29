import java.util.Scanner;

// Questão 03 — Avaliações de filmes (Bubble Sort, ordem DECRESCENTE)
public class Q03 {

    // Bubble Sort: compara vizinhos e troca se estiverem fora de ordem.
    // Como queremos do MAIOR para o MENOR, trocamos quando o da esquerda é menor.
    static void bubbleSortDecrescente(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            for (int j = 0; j < v.length - 1 - i; j++) {
                if (v[j] < v[j + 1]) {
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] notas = new int[n];
        for (int i = 0; i < n; i++) {
            notas[i] = sc.nextInt();
        }

        bubbleSortDecrescente(notas);

        System.out.print("Avaliacoes ordenadas:");
        for (int i = 0; i < n; i++) {
            System.out.print(" " + notas[i]);
        }
        System.out.println();
        // em ordem decrescente: a melhor é a primeira, a pior é a última
        System.out.println("Melhor avaliacao: " + notas[0]);
        System.out.println("Pior avaliacao: " + notas[n - 1]);
        sc.close();
    }
}
