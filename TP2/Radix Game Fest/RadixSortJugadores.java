import java.util.LinkedList;
import java.util.Queue;

public class RadixSortJugadores {
    public static void radixSort(Jugador[] vec) {
        int maxDigits = getMaxDigits(vec); // cantidad de digitos del maximo elemento

        for (int d = 1; d <= maxDigits; d++) {
            // crea las urnas para los dígitos 0-9
            @SuppressWarnings("unchecked")
            Queue<Jugador>[] urn = (Queue<Jugador>[]) new LinkedList[10]; // crea una cola de jugadores
            for (int i = 0; i < urn.length; i++) {
                urn[i] = new LinkedList<>();
            }

            // coloca cada elemento en la urna correspondiente segun el digito d
            for (Jugador v : vec) {
                urn[getKey(v.getPuntuacion(), d)].add(v);
            }

            // recupera los elementos de las urnas en el arreglo
            int j = 0;
            for (int i = 0; i < urn.length; i++) {
                while (!urn[i].isEmpty()) {
                    vec[j++] = urn[i].remove();
                }
            }
        }
    }

    // obtiene el digito d (1=unidad, 2=decena, 3=centena, etc.) de un numero
    private static int getKey(int value, int d) {
        return (value / (int) Math.pow(10, d - 1)) % 10;
    }

    // obtiene la cantidad de digitos del numero mas grande en el arreglo
    private static int getMaxDigits(Jugador[] vec) {
        int max = vec[0].getPuntuacion();
        for (Jugador v : vec) {
            if (v.getPuntuacion() > max)
                max = v.getPuntuacion();
        }
        return Integer.toString(max).length();
    }
}
