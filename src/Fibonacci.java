package src;

/**
 * Autor: Fernanda Ximena Garcia Salazar
 * Fecha: 04/09/2025
 * Descripción: Calcula Fibonacci de tres maneras:
 *   - Directa: se llama a sí misma con n-1 y n-2.
 *   - Indirecta: dos métodos se llaman entre sí.
 *   - Con memoización: guarda resultados ya calculados.
 */
public class Fibonacci {

    private static final int LIMITE_N = 92; // máximo valor que cabe en long

    /**
     * Versión directa de Fibonacci usando recursión simple.
     * Aplica la definición matemática F(n) = F(n-1) + F(n-2)
     * de forma recursiva hasta llegar a los casos base F(0)=0 y F(1)=1.
     */
    public static long fibDirecta(int n) {
        validarRango(n);
        if (n < 2) return n;
        return fibDirecta(n - 1) + fibDirecta(n - 2);
    }

    /**
     * Versión indirecta usando recursión mutua entre dos métodos.
     * Los métodos a() y b() se llaman alternadamente,
     * pero ambos implementan la misma lógica de Fibonacci, creando
     * un patrón de recursión cruzada.
     */
    public static long fibIndirecta(int n) {
        validarRango(n);
        return a(n);
    }
    
    private static long a(int n) {
        if (n < 2) return n;
        return b(n - 1) + b(n - 2);
    }
    
    private static long b(int n) {
        if (n < 2) return n;
        return a(n - 1) + a(n - 2);
    }

    /**
     * Versión optimizada con memoización.
     * Usa un arreglo para almacenar resultados ya calculados.
     * Antes de calcular F(k), verifica si ya está en el memo. Si no está,
     * lo calcula recursivamente y lo guarda para futuras consultas.
     */
    public static long fibMemoizada(int n) {
        validarRango(n);
        long[] memo = new long[n + 1];
        for (int i = 0; i <= n; i++) memo[i] = -1L;
        return fibMemo(n, memo);
    }
    private static long fibMemo(int n, long[] memo) {
        if (n < 2) return n;
        if (memo[n] != -1L) return memo[n]; // resultado ya calculado
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    private static void validarRango(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser ≥ 0");
        if (n > LIMITE_N) throw new IllegalArgumentException("n demasiado grande (máx " + LIMITE_N + ")");
    }
}