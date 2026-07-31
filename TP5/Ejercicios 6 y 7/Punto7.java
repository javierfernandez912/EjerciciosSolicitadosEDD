public class Punto7 {

    public static void main(String[] args) {

        Graph grafo2 = new Graph(6);
        for (int i = 1; i < 7; i++) {
            grafo2.insertVertex(i);
        }

        // conecta los nodos con su respectivo peso
        grafo2.insertEdge(1, 2, 3);
        grafo2.insertEdge(1, 4, 12);
        grafo2.insertEdge(2, 5, 1);
        grafo2.insertEdge(2, 6, 3);
        grafo2.insertEdge(3, 2, 4);
        grafo2.insertEdge(5, 4, 7);
        grafo2.insertEdge(5, 6, 1);
        grafo2.insertEdge(6, 3, 2);

        // a) Emplear el algoritmo de Dijkstra para encontrar los caminos más cortos
        // que van del vértice “1” a los otros vértices.

        System.out.println("Algoritmo de Dijkstra de 1 con respecto al resto de vertices:\n");
        grafo2.dijkstraAlgorithm(1);
        System.out.println();

        // b) Utilizar el algoritmo de Floyd para encontrar las distancias más cortas
        // entre todos los pares de puntos. Construir también la matriz P que permita
        // recuperar los caminos más cortos.

        // muestra la matriz de distancia del algoritmo de floyd
        System.out.println(
                "Algoritmo de Floyd. Matriz de distancias entre mas cortas entre todos los pares de puntos: \n");
        grafo2.printFloyd();

        // muestra la matriz de recorrido del algoritmo de floyd
        System.out.println("\nMatriz de recorrido: ");
        grafo2.printMatrizRecorrido();

    }

}
