package src;

import java.util.*;

/**
 * Autor: Fernanda Ximena Garcia Salazar
 * Fecha: 04/09/2025
 * Descripción: Revisa si existe un subconjunto de números que sume un objetivo.
 * Se resuelve con backtracking (probar y retroceder).
 */
public class SubsetSum {

    /**
     * Backtracking para encontrar si existe subconjunto con suma objetivo
     */
    public static boolean existeSubconjunto(int[] nums, int objetivo) {
        boolean soloPositivos = Arrays.stream(nums).allMatch(x -> x >= 0);
        return backtrackExiste(nums, 0, objetivo, soloPositivos);
    }

    /**
     * Recursión para cada elemento decide incluir/excluir
     */
    private static boolean backtrackExiste(int[] nums, int i, int restante, boolean poda) {
        if (restante == 0) return true;
        if (i == nums.length) return false;
        if (poda && restante < 0) return false;

        if (backtrackExiste(nums, i + 1, restante - nums[i], poda)) return true;
        return backtrackExiste(nums, i + 1, restante, poda);
    }

    /**
     * Encuentra un subconjunto específico que suma el objetivo
     */
    public static List<Integer> encontrarSubconjunto(int[] nums, int objetivo) {
        List<Integer> actual = new ArrayList<>();
        List<Integer> resultado = new ArrayList<>();
        boolean soloPositivos = Arrays.stream(nums).allMatch(x -> x >= 0);

        backtrackEncontrar(nums, 0, objetivo, actual, resultado, soloPositivos);
        return resultado;
    }

    /** Construye la lista con add/remove */
    private static boolean backtrackEncontrar(int[] nums, int i, int restante,
                                              List<Integer> actual, List<Integer> resultado,
                                              boolean poda) {
        if (restante == 0) {
            resultado.clear();
            resultado.addAll(actual);
            return true;
        }
        if (i == nums.length) return false;
        if (poda && restante < 0) return false;

        actual.add(nums[i]);
        if (backtrackEncontrar(nums, i + 1, restante - nums[i], actual, resultado, poda)) return true;
        actual.remove(actual.size() - 1);

        return backtrackEncontrar(nums, i + 1, restante, actual, resultado, poda);
    }
}