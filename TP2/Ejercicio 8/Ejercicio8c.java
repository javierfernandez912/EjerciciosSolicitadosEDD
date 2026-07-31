public class Ejercicio8c {
    public static void quickSort(int[] vec) {
        quickSort(vec, 0, vec.length - 1);
    }

    private static void quickSort(int[] vec, int first, int last) { // ejercicio 8c, el pivote debe ser la mediana entre
                                                                    // el primer y el ultimo elemento.
        int center = (first + last) / 2; // toma como mediana al elemento que divide en dos mitades el arreglo
        if (vec.length % 2 == 0) {
            center = (center - 1 + center) / 2; // toma como mediana a los 2 elementos que dividen en mitades al
                                                // arreglo, si el arreglo tiene un numero par de elementos.
        }
        if (first < last) {
            center = division(vec, first, last, center);
            quickSort(vec, first, center);
            if (center == first) {
                quickSort(vec, center + 1, last);
            } else {
                quickSort(vec, center, last);
            }
        }
    }

    private static int division(int[] vec, int first, int last, int center) {
        int left, right, data;
        data = vec[center];
        left = first;
        right = last;

        do {
            while (left < right && vec[left] < data) {
                left++;
            }
            while (left < right && vec[right] > data) {
                right--;
            }
            if (left < right) {
                interChange(vec, left, right);
                left++;
                right--;
                /*
                 * for (int num : vec) {
                 * System.out.print(num + " "); // imprime para ver la cantidad de intercambios
                 * del metodo, no usar
                 * // como codigo
                 * }
                 * System.out.println();
                 */
            }
        } while (left < right);

        if (left < right) {
            int pos = right;
            right = left;
            left = pos;
        }

        return left;
    }

    public static void interChange(int[] vec, int i, int j) {
        int temp = vec[i];
        vec[i] = vec[j];
        vec[j] = temp;
    }
}
