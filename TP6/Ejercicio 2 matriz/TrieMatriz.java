import java.util.ArrayList;

/*
2. Implementar las operaciones básicas del TDA Arbol Trie usando:
a) Matriz.
*/
public class TrieMatriz {
    private ArrayList<int[]> matriz; // usa un arraylist
    private int estadoActual;

    public TrieMatriz() {
        matriz = new ArrayList<>();
        matriz.add(crearFilaVacia());
        estadoActual = 0;
    }

    private int[] crearFilaVacia() {
        int[] fila = new int[27];
        for (int i = 0; i < 27; i++) {
            fila[i] = -1;
        }
        return fila;
    }

    private int getPosition(char c) {
        if (c == '@')
            return 0;
        else if (c >= 'a' && c <= 'z')
            return c - 'a' + 1;
        else
            return -1;
    }

    public void insertWord(String word) {
        int estado = 0;

        for (int i = 0; i < word.length(); i++) {
            int pos = getPosition(word.charAt(i));

            if (pos != -1) {
                if (matriz.get(estado)[pos] == -1) {
                    estadoActual++;
                    matriz.add(crearFilaVacia());
                    matriz.get(estado)[pos] = estadoActual;
                }
                estado = matriz.get(estado)[pos];
            }
        }
        matriz.get(estado)[0] = estado;
    }

    public boolean searchWord(String word) {
        int estado = 0;

        for (int i = 0; i < word.length(); i++) {
            int pos = getPosition(word.charAt(i));
            if (pos != -1) {
                if (matriz.get(estado)[pos] == -1) {
                    return false;
                }
                estado = matriz.get(estado)[pos];
            }
        }
        return matriz.get(estado)[0] != -1;
    }
}