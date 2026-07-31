public class MainMatriz {
    public static void main(String[] args) {
        System.out.println("Prueba ejercicio 2a\n");
        TrieMatriz trieMatriz = new TrieMatriz();

        // carga de palabras (ejercicio 2a)
        String[] palabrasB = {
                "xml", "xmls", "xhtml", "xsl",
                "py", "pyw", "pyi", "python", "pip", "php", "perl"
        };

        for (String p : palabrasB) {
            trieMatriz.insertWord(p);
        }

        // pruebas de busqueda (ejercicio 2a)
        System.out.println("Existe 'pyi' en la matriz?: " + trieMatriz.searchWord("pyi"));
        System.out.println("Existe 'xhtml' en la matriz?: " + trieMatriz.searchWord("xhtml"));
        System.out.println("Existe 'perl' en la matriz?: " + trieMatriz.searchWord("perl"));
        System.out.println("Existe 'xsd' en la matriz?: " + trieMatriz.searchWord("xsd"));
        System.out.println("Existe 'p' (prefijo)?: " + trieMatriz.searchWord("p"));
    }

}
