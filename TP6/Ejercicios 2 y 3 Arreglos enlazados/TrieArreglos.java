/*
2. Implementar las operaciones básicas del TDA Arbol Trie usando:
b) Arreglos enlazados.
*/
public class TrieArreglos {
    TrieNode root;
    final int end = 26;
    final int begin = 0;

    public TrieArreglos() {
        root = new TrieNode(end);
    }

    // segunda implementacion de getPosition
    private static int getPosition(char c) {
        Character caux = new Character(c);
        if (c == '@')
            return 0;
        else if (c >= 'a' && c <= 'z')
            return caux.hashCode() - 96;
        else
            return -1;
    }

    // 2b Insercion basica
    public void insertWord(String word) {
        TrieNode t = root;
        int i = 0, pos;

        while (i < word.length()) {
            pos = getPosition(word.charAt(i));
            if (pos != -1) {
                if (t.getValueAt(pos) == null) {
                    t.setValueAt(pos, new TrieNode(end));
                }
                t = t.getValueAt(pos);
            }
            i++;
        }
        t.setValueAt(begin, new TrieNode(end));
    }

    // 2b implementacion basica de busqueda
    public boolean searchWord(String word) {
        TrieNode t = root;
        int i = 0, pos;
        if (t == null)
            return false;

        while (i < word.length()) {
            pos = getPosition(word.charAt(i));
            if (pos != -1 && t.getValueAt(pos) != null) {
                t = t.getValueAt(pos);
                i++;
            } else {
                return false;
            }
        }
        return t.getValueAt(begin) != null;
    }

    // 3a) Devolver la cantidad de palabras almacenadas en el Arbol Trie.

    public int contarPalabras() {
        return contarRecursivo(root);
    }

    private int contarRecursivo(TrieNode nodo) {
        if (nodo == null)
            return 0;
        int cantidad = 0;

        // si hay un nodo en la posicion 0 contabilizamos una palabra
        if (nodo.getValueAt(begin) != null) {
            cantidad++;
        }

        // recorre el resto del abecedario
        for (int i = 1; i <= end; i++) {
            if (nodo.getValueAt(i) != null) {
                cantidad += contarRecursivo(nodo.getValueAt(i));
            }
        }
        return cantidad;
    }

    // 3b) Listar todas las palabras almacenadas en el Arbol Trie.
    public void listarPalabras() {
        System.out.println("Palabras en el árbol:");
        listarRecursivo(root, "");
    }

    private void listarRecursivo(TrieNode nodo, String palabraActual) {
        if (nodo == null)
            return;

        // si encuentra un "@", imprime la palabra
        if (nodo.getValueAt(begin) != null) {
            System.out.println("- " + palabraActual);
        }

        for (int i = 1; i <= end; i++) {
            if (nodo.getValueAt(i) != null) {
                char letra = (char) (i + 96);
                listarRecursivo(nodo.getValueAt(i), palabraActual + letra);
            }
        }
    }

    // 3c) Mostrar todas las palabras almacenadas en un Arbol Trie, que comienzan con
    // un determinado prefijo.
    public void listarPorPrefijo(String prefijo) {
        TrieNode t = root;
        int pos;

        // se mueve hasta el prefijo
        for (int i = 0; i < prefijo.length(); i++) {
            pos = getPosition(prefijo.charAt(i));
            if (pos == -1 || t.getValueAt(pos) == null) {
                System.out.println("No hay palabras con el prefijo: " + prefijo);
                return;
            }
            t = t.getValueAt(pos);
        }

        // si el prefijo existe, lista todo lo que tiene ese prefijo
        System.out.println("Palabras con prefijo '" + prefijo + "':");
        listarRecursivo(t, prefijo);
    }
}