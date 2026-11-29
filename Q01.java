import java.util.Scanner;

// Questão 01 — Vendas anuais (Insertion Sort + mediana)
public class Q01 {

    // Insertion Sort: pega cada elemento e "encaixa" no lugar certo
    // entre os que já estão ordenados à esquerda (como organizar cartas na mão).
    static void insertionSort(int[] v) {
        for (int i = 1; i < v.length; i++) {
            int atual = v[i];      // a "carta" que vamos encaixar
            int j = i - 1;
            // empurra para a direita os maiores que a carta atual
            while (j >= 0 && v[j] > atual) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = atual;      // coloca a carta no buraco que sobrou
        }
    }

    // Mediana: o valor do meio. Se a quantidade for par, é a média dos dois do meio.
    static double mediana(int[] v) {
        int n = v.length;
        if (n % 2 == 1) {
            return v[n / 2];
        } else {
            return (v[n / 2 - 1] + v[n / 2]) / 2.0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();                    // número de produtos

        for (int prod = 1; prod <= p; prod++) {
            int n = sc.nextInt();                // quantidade de anos
            int[] vendas = new int[n];
            for (int i = 0; i < n; i++) {
                vendas[i] = sc.nextInt();
            }

            insertionSort(vendas);

            System.out.print("Vendas ordenadas do produto " + prod + ":");
            for (int i = 0; i < n; i++) {
                System.out.print(" " + vendas[i]);
            }
            System.out.println();
            System.out.println("Mediana das vendas do produto " + prod + ": " + mediana(vendas));
        }
        sc.close();
    }
}
