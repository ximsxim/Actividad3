package src;

import java.util.*;

/**
 * Autor: Fernanda Ximena Garcia Salazar
 * Fecha: 04/09/2025
 * Descripción: Menú principal del programa.
 * Permite elegir entre:
 *   1) Fibonacci (3 versiones)
 *   2) Subset Sum (suma de subconjuntos)
 *   3) Sudoku (tablero inicial y solución)
 *   4) Salir
 */
public class Main {

    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            mostrarMenu();
            int opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1 -> ejecutarFibonacci();
                case 2 -> ejecutarSubsetSum();
                case 3 -> ejecutarSudoku();
                case 4 -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción inválida. Intenta otra vez.");
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("==========================");
        System.out.println("  MENÚ PRINCIPAL");
        System.out.println("==========================");
        System.out.println("1) Fibonacci");
        System.out.println("2) Subset Sum");
        System.out.println("3) Sudoku");
        System.out.println("4) Salir");
    }

    // FIBONACCI 
    private static void ejecutarFibonacci() {
        int n = leerEnteroNoNegativo("¿Qué término deseas calcular? ");

        System.out.println("Fibonacci directa    F(" + n + ") = " + Fibonacci.fibDirecta(n));
        System.out.println("Fibonacci indirecta  F(" + n + ") = " + Fibonacci.fibIndirecta(n));
        System.out.println("Fibonacci memoizada  F(" + n + ") = " + Fibonacci.fibMemoizada(n));
    }

    // SUBSET SUM 
    private static void ejecutarSubsetSum() {
        int tam = leerEnteroPositivo("Tamaño del conjunto: ");
        int[] nums = new int[tam];
        System.out.println("Introduce los números:");
        for (int i = 0; i < tam; i++) nums[i] = leerEntero("Elemento[" + (i + 1) +"] = ");
        int objetivo = leerEntero("Objetivo de suma: ");

        if (SubsetSum.existeSubconjunto(nums, objetivo)) {
            List<Integer> solucion = SubsetSum.encontrarSubconjunto(nums, objetivo);
            System.out.println("Sí existe. Ejemplo de subconjunto: " + solucion);
        } else {
            System.out.println("No existe subconjunto con esa suma.");
        }
    }

    // SUDOKU 
    private static void ejecutarSudoku() {
        System.out.println();
        System.out.println("Dificultad:");
        System.out.println("1) Fácil");
        System.out.println("2) Media");
        System.out.println("3) Difícil");
        int dif = leerEntero("Elige dificultad: ");
        if (dif < 1 || dif > 3) dif = 2;

        Sudoku sudoku = new Sudoku();
        int[][] puzzle = sudoku.generarTablero(dif);

        System.out.println("Tablero inicial:");
        Sudoku.imprimirTablero(puzzle);

        String resp = leerLinea("¿Quieres ver la solución? (s/n): ").trim().toLowerCase();
        if (resp.equals("s") || resp.equals("si") || resp.equals("sí")) {
            int[][] copia = Sudoku.copiar(puzzle);
            if (sudoku.resolver(copia)) {
                System.out.println("\nResolviendo con backtracking...");
                System.out.println("Tablero resuelto:");
                Sudoku.imprimirTablero(copia);
            }
        }
    }

    //  UTILIDADES INPUT 
    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(SC.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número entero.");
            }
        }
    }

    private static int leerEnteroNoNegativo(String prompt) {
        int v;
        do { v = leerEntero(prompt); } while (v < 0);
        return v;
    }

    private static int leerEnteroPositivo(String prompt) {
        int v;
        do { v = leerEntero(prompt); } while (v <= 0);
        return v;
    }

    private static String leerLinea(String prompt) {
        System.out.print(prompt);
        return SC.nextLine();
    }
}
