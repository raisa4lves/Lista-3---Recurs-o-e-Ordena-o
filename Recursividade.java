// Parte II — Recursividade (Questões 04 a 12)
// Regra de ouro de toda função recursiva:
//   1) CASO BASE: quando parar (senão ela se chama para sempre)
//   2) PASSO RECURSIVO: resolver um pedaço e chamar a si mesma com um problema MENOR
public class Recursividade {

    // Questão 04 — Fatorial: 5! = 5 * 4 * 3 * 2 * 1
    static long fatorial(int n) {
        if (n == 0) return 1;              // caso base: 0! = 1
        return n * fatorial(n - 1);        // n! = n * (n-1)!
    }

    // Questão 05 — Decimal para binário
    // Ideia: o último dígito binário é o resto da divisão por 2;
    // o resto do número é n / 2, convertido do mesmo jeito.
    static String decimalParaBinario(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";                          // caso base
        return decimalParaBinario(n / 2) + (n % 2);      // "binário de n/2" + último dígito
    }

    // Questão 06 — Potência x^n
    static int potencia(int x, int n) {
        if (n == 0) return 1;              // caso base: qualquer número elevado a 0 é 1
        return x * potencia(x, n - 1);     // x^n = x * x^(n-1)
    }

    // Questão 07 — Primo: testa divisores começando em 2
    // Chamada inicial: ehPrimo(n, 2)
    static boolean ehPrimo(int n, int divisor) {
        if (n < 2) return false;                     // 0 e 1 não são primos
        if (divisor * divisor > n) return true;      // passou da raiz e ninguém dividiu → primo
        if (n % divisor == 0) return false;          // achou um divisor → não é primo
        return ehPrimo(n, divisor + 1);              // testa o próximo divisor
    }

    // Questão 08 — Soma 1 + 2 + ... + N
    static int soma(int n) {
        if (n == 1) return 1;              // caso base
        return n + soma(n - 1);
    }

    // Questão 09 — Soma dos inversos 1 + 1/2 + ... + 1/N
    static double somaInversos(int n) {
        if (n == 1) return 1.0;            // caso base
        return 1.0 / n + somaInversos(n - 1);   // 1.0 (e não 1) para não virar divisão inteira!
    }

    // Questão 10 — Potência x^k só com multiplicação (sem Math.pow)
    static int potenciaMult(int x, int k) {
        if (k == 0) return 1;
        return x * potenciaMult(x, k - 1);
    }

    // Questão 11 — Tribonacci: cada termo é a soma dos 3 anteriores
    static int tribonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 0;
        if (n == 2) return 1;
        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    // a questão pede para "mostrar e retornar"
    static int mostrarTribonacci(int n) {
        int resultado = tribonacci(n);
        System.out.println("Tribonacci(" + n + ") = " + resultado);
        return resultado;
    }

    // Questão 12 — Pell: p(n) = 2*p(n-1) + p(n-2)
    static int pell(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return 2 * pell(n - 1) + pell(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("Q04 - fatorial(5) = " + fatorial(5));
        System.out.println("Q05 - decimalParaBinario(10) = " + decimalParaBinario(10));
        System.out.println("Q06 - potencia(2, 10) = " + potencia(2, 10));
        System.out.println("Q07 - ehPrimo(7, 2) = " + ehPrimo(7, 2) + " | ehPrimo(12, 2) = " + ehPrimo(12, 2));
        System.out.println("Q08 - soma(10) = " + soma(10));
        System.out.println("Q09 - somaInversos(4) = " + somaInversos(4));
        System.out.println("Q10 - potenciaMult(3, 4) = " + potenciaMult(3, 4));
        System.out.print("Q11 - ");
        mostrarTribonacci(10);
        System.out.print("Q12 - Pell de 0 a 9:");
        for (int i = 0; i <= 9; i++) System.out.print(" " + pell(i));
        System.out.println();
    }
}
