/**
 * Clase que representa un sistema de ordenamiento de arreglos
 * Implementa los algoritmos QuickSort y MergeSort de forma recursiva
 * @author Programación I - Universidad de Cundinamarca
 */
public class OrdenadorArreglos {
    
    // ==================== ATRIBUTOS ====================
    private int[] arreglo;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Constructor que recibe un arreglo para ser ordenado
     * @param arreglo Arreglo de enteros a ordenar
     */
    public OrdenadorArreglos(int[] arreglo) {
        this.arreglo = copiarArreglo(arreglo);
    }
    
    // ==================== MÉTODOS PÚBLICOS ====================
    
    /**
     * Muestra el contenido del arreglo en pantalla
     * @param mensaje Mensaje descriptivo a mostrar antes del arreglo
     */
    public void mostrarArreglo(String mensaje) {
        System.out.print(mensaje + "[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    /**
     * Ordena el arreglo usando el algoritmo QuickSort
     */
    public void ordenarQuickSort() {
        quickSortRecursivo(0, arreglo.length - 1);
    }
    
    /**
     * Ordena el arreglo usando el algoritmo MergeSort
     */
    public void ordenarMergeSort() {
        mergeSortRecursivo(0, arreglo.length - 1);
    }
    
    /**
     * Reinicia el arreglo con los valores originales
     * @param arregloOriginal Arreglo original para restaurar
     */
    public void reiniciarArreglo(int[] arregloOriginal) {
        this.arreglo = copiarArreglo(arregloOriginal);
    }
    
    /**
     * Obtiene una copia del arreglo actual
     * @return Copia del arreglo
     */
    public int[] obtenerArreglo() {
        return copiarArreglo(arreglo);
    }
    
    // ==================== MÉTODOS QUICKSORT ====================
    
    /**
     * Método recursivo que implementa QuickSort
     * @param inicio Índice inicial del subarreglo
     * @param fin Índice final del subarreglo
     */
    private void quickSortRecursivo(int inicio, int fin) {
        // Caso base: si el subarreglo tiene 0 o 1 elemento, ya está ordenado
        if (inicio < fin) {
            // Obtener la posición del pivote después de la partición
            int posicionPivote = particionar(inicio, fin);
            
            // Llamada recursiva para ordenar la parte izquierda
            quickSortRecursivo(inicio, posicionPivote - 1);
            
            // Llamada recursiva para ordenar la parte derecha
            quickSortRecursivo(posicionPivote + 1, fin);
        }
    }
    
    /**
     * Método auxiliar que particiona el arreglo alrededor de un pivote
     * @param inicio Índice inicial
     * @param fin Índice final
     * @return Posición del pivote después de la partición
     */
    private int particionar(int inicio, int fin) {
        // Seleccionar el último elemento como pivote
        int pivote = arreglo[fin];
        
        // Índice del elemento más pequeño
        int i = inicio - 1;
        
        // Recorrer el arreglo desde inicio hasta fin-1
        for (int j = inicio; j < fin; j++) {
            // Si el elemento actual es menor o igual al pivote
            if (arreglo[j] <= pivote) {
                i++;
                // Intercambiar arreglo[i] con arreglo[j]
                intercambiar(i, j);
            }
        }
        
        // Intercambiar el pivote con su posición correcta
        intercambiar(i + 1, fin);
        
        // Retornar la posición del pivote
        return i + 1;
    }
    
    /**
     * Método auxiliar para intercambiar dos elementos del arreglo
     * @param posicion1 Primera posición
     * @param posicion2 Segunda posición
     */
    private void intercambiar(int posicion1, int posicion2) {
        int temporal = arreglo[posicion1];
        arreglo[posicion1] = arreglo[posicion2];
        arreglo[posicion2] = temporal;
    }
    
    // ==================== MÉTODOS MERGESORT ====================
    
    /**
     * Método recursivo que implementa MergeSort
     * @param inicio Índice inicial del subarreglo
     * @param fin Índice final del subarreglo
     */
    private void mergeSortRecursivo(int inicio, int fin) {
        // Caso base: si el subarreglo tiene más de un elemento
        if (inicio < fin) {
            // Encontrar el punto medio (evita desbordamiento)
            int medio = inicio + (fin - inicio) / 2;
            
            // Llamada recursiva para la mitad izquierda
            mergeSortRecursivo(inicio, medio);
            
            // Llamada recursiva para la mitad derecha
            mergeSortRecursivo(medio + 1, fin);
            
            // Mezclar las dos mitades ordenadas
            mezclar(inicio, medio, fin);
        }
    }
    
    /**
     * Método auxiliar que mezcla dos subarreglos ordenados
     * @param inicio Índice inicial
     * @param medio Índice medio (punto de división)
     * @param fin Índice final
     */
    private void mezclar(int inicio, int medio, int fin) {
        // Calcular tamaños de los subarreglos
        int tamañoIzquierdo = medio - inicio + 1;
        int tamañoDerecho = fin - medio;
        
        // Crear arreglos temporales
        int[] arregloIzquierdo = new int[tamañoIzquierdo];
        int[] arregloDerecho = new int[tamañoDerecho];
        
        // Copiar datos a los arreglos temporales
        for (int i = 0; i < tamañoIzquierdo; i++) {
            arregloIzquierdo[i] = arreglo[inicio + i];
        }
        for (int j = 0; j < tamañoDerecho; j++) {
            arregloDerecho[j] = arreglo[medio + 1 + j];
        }
        
        // Índices iniciales de los subarreglos y del arreglo principal
        int i = 0;      // Índice para arregloIzquierdo
        int j = 0;      // Índice para arregloDerecho
        int k = inicio; // Índice para el arreglo principal
        
        // Mezclar los elementos en orden
        while (i < tamañoIzquierdo && j < tamañoDerecho) {
            if (arregloIzquierdo[i] <= arregloDerecho[j]) {
                arreglo[k] = arregloIzquierdo[i];
                i++;
            } else {
                arreglo[k] = arregloDerecho[j];
                j++;
            }
            k++;
        }
        
        // Copiar elementos restantes del arreglo izquierdo (si los hay)
        while (i < tamañoIzquierdo) {
            arreglo[k] = arregloIzquierdo[i];
            i++;
            k++;
        }
        
        // Copiar elementos restantes del arreglo derecho (si los hay)
        while (j < tamañoDerecho) {
            arreglo[k] = arregloDerecho[j];
            j++;
            k++;
        }
    }
    
    // ==================== MÉTODOS AUXILIARES ====================
    
    /**
     * Crea una copia independiente de un arreglo
     * @param arregloOriginal Arreglo a copiar
     * @return Nueva copia del arreglo
     */
    private int[] copiarArreglo(int[] arregloOriginal) {
        int[] copia = new int[arregloOriginal.length];
        for (int i = 0; i < arregloOriginal.length; i++) {
            copia[i] = arregloOriginal[i];
        }
        return copia;
    }
}