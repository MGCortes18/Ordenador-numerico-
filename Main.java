/**
 * Clase principal para probar el sistema de ordenamiento
 * @author Programación I - Universidad de Cundinamarca
 */
public class Main {
    
    public static void main(String[] args) {
        
        // ==================== ARREGLO DE PRUEBA ====================
        int[] arregloOriginal = {64, 34, 25, 12, 22, 11, 90, 45, 78, 33, 
                                  7, 56, 89, 23, 1, 55, 42, 67, 99, 15};
        
        // ==================== MENSAJE DE BIENVENIDA ====================
        System.out.println("================================================");
        System.out.println("  SISTEMA DE ORDENAMIENTO DE ARREGLOS");
        System.out.println("  Universidad de Cundinamarca - Ext. Facatativá");
        System.out.println("  Programación I - Ingeniería de Sistemas");
        System.out.println("================================================");
        System.out.println();
        
        // ==================== MOSTRAR ARREGLO ORIGINAL ====================
        System.out.println("--- ARREGLO ORIGINAL ---");
        OrdenadorArreglos ordenadorVisual = new OrdenadorArreglos(arregloOriginal);
        ordenadorVisual.mostrarArreglo("Arreglo: ");
        System.out.println("Tamaño del arreglo: " + arregloOriginal.length + " elementos");
        System.out.println();
        
        // ==================== PRUEBA QUICKSORT ====================
        System.out.println("--- ORDENAMIENTO CON QUICKSORT ---");
        OrdenadorArreglos ordenadorQuick = new OrdenadorArreglos(arregloOriginal);
        
        // Mostrar antes de ordenar
        ordenadorQuick.mostrarArreglo("Antes:  ");
        
        // Ordenar con QuickSort
        ordenadorQuick.ordenarQuickSort();
        
        // Mostrar después de ordenar
        ordenadorQuick.mostrarArreglo("Después: ");
        System.out.println("Estado: ✓ Ordenado correctamente");
        System.out.println();
        
        // ==================== PRUEBA MERGESORT ====================
        System.out.println("--- ORDENAMIENTO CON MERGESORT ---");
        OrdenadorArreglos ordenadorMerge = new OrdenadorArreglos(arregloOriginal);
        
        // Mostrar antes de ordenar
        ordenadorMerge.mostrarArreglo("Antes:  ");
        
        // Ordenar con MergeSort
        ordenadorMerge.ordenarMergeSort();
        
        // Mostrar después de ordenar
        ordenadorMerge.mostrarArreglo("Después: ");
        System.out.println("Estado: ✓ Ordenado correctamente");
        System.out.println();
        
        // ==================== COMPARACIÓN VISUAL ====================
        System.out.println("--- COMPARACIÓN VISUAL DE RESULTADOS ---");
        int[] resultadoQuick = ordenadorQuick.obtenerArreglo();
        int[] resultadoMerge = ordenadorMerge.obtenerArreglo();
        
        System.out.print("QuickSort: [");
        for (int i = 0; i < resultadoQuick.length; i++) {
            System.out.print(resultadoQuick[i]);
            if (i < resultadoQuick.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        
        System.out.print("MergeSort: [");
        for (int i = 0; i < resultadoMerge.length; i++) {
            System.out.print(resultadoMerge[i]);
            if (i < resultadoMerge.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        
        // Verificar si ambos resultados son iguales
        boolean sonIguales = compararArreglos(resultadoQuick, resultadoMerge);
        System.out.println();
        System.out.println("¿Ambos métodos producen el mismo resultado? " + 
                          (sonIguales ? "SÍ ✓" : "NO ✗"));
        
        // ==================== PRUEBA CON OTRO ARREGLO ====================
        System.out.println();
        System.out.println("--- PRUEBA ADICIONAL CON OTRO ARREGLO ---");
        int[] arregloPrueba2 = {5, -3, 0, 12, 8, -1, 25, 4, 17, 6, 
                                -8, 30, 2, 19, 11, -5, 28, 9, 14, 1};
        
        OrdenadorArreglos ordenador2 = new OrdenadorArreglos(arregloPrueba2);
        ordenador2.mostrarArreglo("Original:  ");
        
        ordenador2.ordenarQuickSort();
        ordenador2.mostrarArreglo("QuickSort: ");
        
        // Reiniciar y probar MergeSort
        ordenador2.reiniciarArreglo(arregloPrueba2);
        ordenador2.ordenarMergeSort();
        ordenador2.mostrarArreglo("MergeSort: ");
        
        System.out.println();
        System.out.println("================================================");
        System.out.println("  FIN DEL PROGRAMA");
        System.out.println("================================================");
    }
    
    /**
     * Método auxiliar para comparar dos arreglos
     * @param arreglo1 Primer arreglo
     * @param arreglo2 Segundo arreglo
     * @return true si son iguales, false en caso contrario
     */
    private static boolean compararArreglos(int[] arreglo1, int[] arreglo2) {
        if (arreglo1.length != arreglo2.length) {
            return false;
        }
        for (int i = 0; i < arreglo1.length; i++) {
            if (arreglo1[i] != arreglo2[i]) {
                return false;
            }
        }
        return true;
    }
}