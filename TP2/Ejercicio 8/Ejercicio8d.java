import java.util.Random;

public class Ejercicio8d {
    public static void quickSort(int[] vec) {
        quickSort(vec, 0, vec.length - 1);
    }

    private static void quickSort(int[] vec, int first, int last) {
        if (first < last) {
            int indice1;
            int indice2;
            do { // toma 2 pivotes al azar
                indice1 = new Random().nextInt(last - first + 1) + first;
                indice2 = new Random().nextInt(last - first + 1) + first;
            } while (indice1 == indice2);
            if (vec[indice1] > vec[indice2]) { // verifica que el piv1 < piv2
                int aux = indice1;
                indice1 = indice2;
                indice2 = aux;
            }

            interChange(vec, first, indice1);
            if (indice2 == first) {
                indice2 = indice1;
            }
            interChange(vec, last, indice2);

            int pivote1 = vec[first];
            int pivote2 = vec[last];

            int[] pos = division(vec, first, last, pivote1, pivote2);
            int pos1 = pos[0];
            int pos2 = pos[1];

            quickSort(vec, first, pos1 - 1);
            quickSort(vec, pos1 + 1, pos2 - 1);
            quickSort(vec, pos2 + 1, last);
        }
    }

    private static int[] division(int[] vec, int first, int last, int center1, int center2) {
        int[] pivotes = new int[2];
        int left, right;
        left = first + 1;
        right = last - 1;
        int i = left;

        int p1 = center1;
        int p2 = center2;

        while (i <= right) {
            if (vec[i] < p1) {
                interChange(vec, i, left);
                left++;
                i++;
            } else if (vec[i] > p2) {
                interChange(vec, i, right);
                right--;
            } else {
                i++;
            }
        }
        int pos1 = left - 1;
        int pos2 = right + 1;

        interChange(vec, first, pos1);
        interChange(vec, last, pos2);

        if (pos1 < first)
            pos1 = first;
        if (pos2 > last)
            pos2 = last;
        pivotes[0] = pos1;
        pivotes[1] = pos2;
        return pivotes;
    }

    public static void interChange(int[] vec, int i, int j) {
        int temp = vec[i];
        vec[i] = vec[j];
        vec[j] = temp;
    }
}
