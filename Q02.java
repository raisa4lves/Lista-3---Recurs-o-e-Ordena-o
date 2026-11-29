import java.util.Locale;
import java.util.Scanner;

// Questão 02 — Preços de livros (Selection Sort)
public class Q02 {

    // Selection Sort: em cada rodada, procura o MENOR elemento do resto
    // e troca ele de lugar com a posição atual.
    static void selectionSort(double[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int posMenor = i;                       // supõe que o menor é o atual
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[posMenor]) {
                    posMenor = j;                   // achou um menor
                }
            }
            // troca v[i] com o menor encontrado
            double temp = v[i];
            v[i] = v[posMenor];
            v[posMenor] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);   // para ler "19.99" com ponto (no Brasil o padrão é vírgula)
        int s = sc.nextInt();      // número de seções

        for (int sec = 1; sec <= s; sec++) {
            int n = sc.nextInt();
            double[] precos = new double[n];
            for (int i = 0; i < n; i++) {
                precos[i] = sc.nextDouble();
            }

            selectionSort(precos);

            System.out.print("Precos ordenados da secao " + sec + ":");
            for (int i = 0; i < n; i++) {
                System.out.print(String.format(Locale.US, " %.2f", precos[i]));
            }
            System.out.println();
            // depois de ordenar: o mais barato é o primeiro, o mais caro é o último
            System.out.println(String.format(Locale.US, "Preco mais barato da secao %d: %.2f", sec, precos[0]));
            System.out.println(String.format(Locale.US, "Preco mais caro da secao %d: %.2f", sec, precos[n - 1]));
        }
        sc.close();
    }
}
