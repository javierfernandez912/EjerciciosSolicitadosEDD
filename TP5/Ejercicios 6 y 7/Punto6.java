public class Punto6 {
    
public static void main(String[] args) {

    Graph grafo2 = new Graph(6);
    for(int i = 1; i<7; i++){
        grafo2.insertVertex(i);
    }
    
    // conecta los vertices con su respectivo peso
    grafo2.insertEdge(1, 2, 3);
    grafo2.insertEdge(1, 4, 12);
    grafo2.insertEdge(2, 5, 1);
    grafo2.insertEdge(2, 6, 3);
    grafo2.insertEdge(3, 2, 4);
    grafo2.insertEdge(5, 4, 7);
    grafo2.insertEdge(5, 6, 1);
    grafo2.insertEdge(6, 3, 2);
    


    //muestra recorrido en profundidad
    System.out.print("Recorrido en profundidad: ");
    grafo2.depthFirstSearch(1);
    System.out.println();

    //muestra recorrido en anchura
    System.out.print("Recorrido en anchura: ");
    grafo2.breadthFirstSearch(1);
    System.out.println();

}

}
