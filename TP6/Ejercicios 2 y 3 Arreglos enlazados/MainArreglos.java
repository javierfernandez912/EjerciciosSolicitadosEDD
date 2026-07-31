public class MainArreglos {
    public static void main(String[] args) {
        System.out.println("Prueba ejercicios 2b y 3a, 3b, y 3c.");

        TrieArreglos trieArreglos = new TrieArreglos();

        //carga de palabras (2b)
        String[] palabrasA = {
                "xml", "xmls", "xhtml", "xsl",
                "py", "pyw", "pyi", "python", "pip", "php", "perl"
        };

        for (String p : palabrasA) {
            trieArreglos.insertWord(p);
        }

        // contrar palabras (3a)
        System.out.println("Total de palabras almacenadas: " + trieArreglos.contarPalabras());
        System.out.println();

        // listar palabras (3b)
        trieArreglos.listarPalabras();
        System.out.println();

        // listar por prefijo (3c)
        trieArreglos.listarPorPrefijo("x");
        System.out.println();
        trieArreglos.listarPorPrefijo("py");
        System.out.println();

        // busquedas (2b)
        System.out.println("Existe 'perl'?: " + trieArreglos.searchWord("perl"));
        System.out.println("Existe 'xsd'?: " + trieArreglos.searchWord("xsd"));
    }
}