package src;

import java.util.*;

/**
 * Autor: Fernanda Ximena Garcia Salazar
 * Fecha: 04/09/2025
 * Descripción: Crea un tablero de Sudoku según dificultad y lo resuelve con backtracking.
 * Usa un contador para saber si la solución es única.
 */
public class Sudoku {

    private static final int N = 9;
    private static final Random RNG = new Random();

    /**
     * Genera tablero: llena completamente y luego vacía celdas según dificultad
     * Dificultad: 1=36 vacías, 2=45 vacías, 3=54 vacías
     */
    public int[][] generarTablero(int dificultad) {
        int[][] completo = new int[N][N];
        if (!llenarBacktracking(completo, 0, 0)) {
            throw new IllegalStateException("No se pudo generar el tablero completo.");
        }
        int vaciar;
        switch (dificultad) {
            case 1 -> vaciar = 36; // fácil
            case 2 -> vaciar = 45; // media
            default -> vaciar = 54; // difícil
        }
        int[][] puzzle = copiar(completo);
        vaciarCeldas(puzzle, vaciar);
        return puzzle;
    }

    /**
     * Backtracking para resolver Sudoku prueba números 1-9 en cada celda vacía
     */
    public boolean resolver(int[][] tablero) {
        for (int fila = 0; fila < N; fila++) {
            for (int col = 0; col < N; col++) {
                if (tablero[fila][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (esSeguro(tablero, fila, col, num)) {
                            tablero[fila][col] = num;
                            if (resolver(tablero)) return true;
                            tablero[fila][col] = 0; // backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Cuenta soluciones hasta un límite para verificar unicidad
     */
    public int contarSolucionesConLimite(int[][] tablero, int limite) {
        return contar(tablero, 0, 0, limite, 0);
    }

    /**
     * Recursión que cuenta soluciones, se detiene al alcanzar el límite
     */
    private int contar(int[][] tablero, int fila, int col, int limite, int cont) {
        if (fila == N) return cont + 1;
        if (cont >= limite) return cont;

        int sigFila = (col == N - 1) ? fila + 1 : fila;
        int sigCol = (col + 1) % N;

        if (tablero[fila][col] != 0) return contar(tablero, sigFila, sigCol, limite, cont);

        for (int num = 1; num <= 9; num++) {
            if (esSeguro(tablero, fila, col, num)) {
                tablero[fila][col] = num;
                cont = contar(tablero, sigFila, sigCol, limite, cont);
                tablero[fila][col] = 0;
                if (cont >= limite) return cont;
            }
        }
        return cont;
    }

    public static void imprimirTablero(int[][] tablero) {
        for (int i = 0; i < N; i++) {
            if (i % 3 == 0 && i != 0) System.out.println("------+-------+------");
            for (int j = 0; j < N; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(tablero[i][j] == 0 ? ". " : tablero[i][j] + " ");
            }
            System.out.println();
        }
    }

    /**
     * Llena tablero completo con backtracking y números aleatorios
     */
    private boolean llenarBacktracking(int[][] tablero, int fila, int col) {
        if (fila == N) return true;
        int sigFila = (col == N - 1) ? fila + 1 : fila;
        int sigCol = (col + 1) % N;

        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums, RNG);

        for (int num : nums) {
            if (esSeguro(tablero, fila, col, num)) {
                tablero[fila][col] = num;
                if (llenarBacktracking(tablero, sigFila, sigCol)) return true;
                tablero[fila][col] = 0;
            }
        }
        return false;
    }

    private void vaciarCeldas(int[][] tablero, int vaciar) {
        int celdas = vaciar;
        while (celdas > 0) {
            int fila = RNG.nextInt(N);
            int col = RNG.nextInt(N);
            if (tablero[fila][col] != 0) {
                tablero[fila][col] = 0;
                celdas--;
            }
        }
    }

    /** Verifica fila, columna y cuadro 3x3 */
    private boolean esSeguro(int[][] tablero, int fila, int col, int num) {
        for (int i = 0; i < N; i++) {
            if (tablero[fila][i] == num || tablero[i][col] == num) return false;
        }
        int startFila = fila - fila % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (tablero[startFila + i][startCol + j] == num) return false;
        return true;
    }

    public static int[][] copiar(int[][] original) {
        int[][] copia = new int[N][N];
        for (int i = 0; i < N; i++) System.arraycopy(original[i], 0, copia[i], 0, N);
        return copia;
    }
}