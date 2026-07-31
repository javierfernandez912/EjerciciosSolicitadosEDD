import java.util.Vector;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;


public class Graph {
    private Vertex[] vertices;
    private int vertexPosition;
    private int vertexQuantity;
    private boolean[][] edges; // matriz de adyacencia para determinar las aristas
    private int[][] adjacencyMatrix; // matriz para peso de las aristas
    private final int INFINITO = Integer.MAX_VALUE;
    // floyd
    private int[][] floyd;      // matriz de distancia
    private int[][] recorrido;  // matriz de recorridos
    private boolean updated;

    public Graph(int quantity) {
        vertexQuantity = quantity;
        vertices = new Vertex[vertexQuantity];
        vertexPosition = 0;
        edges = new boolean[vertexQuantity][vertexQuantity];
        adjacencyMatrix = new int[vertexQuantity][vertexQuantity];
        
        // inicializa los arreglos del floyd
        floyd = new int[vertexQuantity][vertexQuantity];
        recorrido = new int[vertexQuantity][vertexQuantity];
        updated = false;

        for (int i = 0; i < vertexQuantity; i++) {
            for (int j = 0; j < vertexQuantity; j++) {
                adjacencyMatrix[i][j] = (i == j) ? 0 : INFINITO;
            }
        }
    }
    

   public void insertVertex(Object element) {
        vertices[vertexPosition] = new Vertex();
        vertices[vertexPosition].setElement(element);
        vertexPosition++;
        updated = false;
    }

    public void insertEdge(Object originElement, Object finishElement, int cost) {
        int originPosition = getVertexOrder(originElement);
        int finishPosition = getVertexOrder(finishElement);
        edges[originPosition][finishPosition] = true;
        adjacencyMatrix[originPosition][finishPosition] = cost;
        updated = false;
    }

    private int getVertexOrder(Object element) {
        int position = 0, order = -1;
        boolean found = false;
        while (position < vertexQuantity && found==false) {
            if (vertices[position].getElement().equals(element)) {
                found = true;
                order = position;
            }
            position++;
        }
        return order;
    }

    // Algoritmo de Dijkstra
    public Vector<Integer> dijkstraAlgorithm(Object vertex) {
        return dijkstra(getVertexOrder(vertex));
    }

    private Vector<Integer> dijkstra(int vertex) {
        Vector<Integer> distance = new Vector<>(vertexQuantity);
        Vector<Integer> toVisit = new Vector<>(vertexQuantity);
        int[] way = new int[vertexQuantity];

        for (int vs = 0; vs < vertexQuantity; vs++) {
            distance.add((vs == vertex) ? 0 : INFINITO);
            toVisit.add(vs);
            way[vs] = -1; // inicializar el arreglo de caminos con -1
        }

        while (!toVisit.isEmpty()) {
            Integer u = minimum(distance, toVisit.iterator());
            toVisit.remove(u);
            int du = ((Integer)distance.get(u.intValue())).intValue();

            if (du != INFINITO) {
                for (int w = 0; w < vertexQuantity; w++) {
                    if (edges[u][w] && toVisit.contains(w)) {
                        int cuw = adjacencyMatrix[u][w];
                        if (du + cuw < distance.get(w)) {
                            distance.set(w, du + cuw);
                            way[w] = u; // se guarda el predecesor en el camino
                        }
                    }
                }
            }
        }

        // muestra el camino desde el vértice inicial a cada vértice
        for (int i = 0; i < vertexQuantity; i++) {
            System.out.print("Camino a " + vertices[i].getElement() + ": ");
            printPath(i, way);
            System.out.println(" con distancia " + distance.get(i));
        }
        
        return distance;
    }

    private Integer minimum(Vector<Integer> distance, Iterator<Integer> toVisitI) {
        Integer vertexMinimum = (Integer)toVisitI.next();
        int distanceMinimum = ((Integer)distance.get(vertexMinimum.intValue())).intValue();

        while (toVisitI.hasNext()) {
            Integer vertex = toVisitI.next();
            int distanceValue = distance.get(vertex);
            if (distanceValue < distanceMinimum) {
                vertexMinimum = vertex;
                distanceMinimum = distanceValue;
            }
        }
        return vertexMinimum;
    }

    // metodo para imprimir el camino usando el arreglo de predecesores
    private void printPath(int vertex, int[] way) {
        if (way[vertex] == -1) {
            System.out.print(vertices[vertex].getElement() + " ");
        } else {
            printPath(way[vertex], way);
            System.out.print(vertices[vertex].getElement() + " ");
        }
    }


    
    public int[][] floyd() {
        if (!updated) {
            for (int i = 0; i < vertexQuantity; i++) {
                for (int j = 0; j < vertexQuantity; j++) {
                    this.floyd[i][j] = this.adjacencyMatrix[i][j];
                    
                    if (i != j && this.adjacencyMatrix[i][j] != INFINITO) {
                        this.recorrido[i][j] = j;
                    } else {
                        this.recorrido[i][j] = -1;
                    }
                }
            }

            for (int u = 0; u < vertexQuantity; u++) {
                for (int v = 0; v < vertexQuantity; v++) {
                    for (int w = 0; w < vertexQuantity; w++) {
                        if (v != u && u != w && this.floyd[v][u] != INFINITO && this.floyd[u][w] != INFINITO) {
                            
                            int nuevaDistancia = this.floyd[v][u] + this.floyd[u][w];
                            
                            if (nuevaDistancia < this.floyd[v][w]) {
                                this.floyd[v][w] = nuevaDistancia;
                                this.recorrido[v][w] = u; 
                            }
                        }
                    }
                }
            }
            updated = true;
        }
        return this.floyd;
    }

    // imprime la matriz de distancias
    public void printFloyd() {
        if (!updated) {
            this.floyd();
        }
        System.out.print(" \t");
        for (int i = 0; i < this.floyd.length; i++) {
            System.out.print(" " + (i + 1) + "\t");
        }
        System.out.println();
        for (int i = 0; i < this.floyd.length; i++) {
            System.out.print("\n" + (i + 1) + "\t");
            for (int j = 0; j < this.floyd.length; j++) {
                int dist = this.floyd[i][j];
                if (dist == INFINITO) {
                    System.out.print(" oo \t");
                } else if (dist == 0) {
                    System.out.print(" - \t");
                } else {
                    System.out.print(" " + this.floyd[i][j] + "\t");
                }
            }
        }
        System.out.println();
    }

    // imprime la matriz de recorrido
    public void printMatrizRecorrido() {
        if (!updated) {
            this.floyd();
        }
        System.out.print(" \t");
        for (int i = 0; i < vertexQuantity; i++) {
            System.out.print(" " + (i + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < vertexQuantity; i++) {
            System.out.print("\n" + (i + 1) + "\t");
            for (int j = 0; j < vertexQuantity; j++) {
                int intermedio = this.recorrido[i][j];
                if (intermedio == -1) {
                    System.out.print(" - \t");
                } else {
                    System.out.print(" " + (intermedio + 1) + "\t");
                }
            }
        }
        System.out.println();
    }

    //recorridos de grafos


    public void depthFirstSearch(Object element){ //recorrido en profundidad
        Vector visited=new Vector(vertexQuantity);
        depthFirst(getVertexOrder(element), visited);
    }

    private void depthFirst(int element, Vector visited){
        System.out.print(vertices[element].getElement()+" ");
        visited.addElement(new Integer(element));
        Enumeration adjs=adjacents(new Integer(element));
        while(adjs.hasMoreElements()){
            Integer adjsOther=(Integer)adjs.nextElement();
            if(!visited.contains(adjsOther))
                depthFirst(adjsOther.intValue(), visited);
        }
    }

    public void breadthFirstSearch(Object element){
        breadthFirst(getVertexOrder(element));
    }

    private void breadthFirst(int element){
        Vector visited = new Vector(vertexQuantity);
        Queue<Integer> explore = new LinkedList<>();
        explore.add(new Integer(element));
        visited.addElement(new Integer(element));
        do{
            Integer vertexOther=(Integer)explore.remove();
            System.out.print(vertices[vertexOther.intValue()].getElement()+" ");
            Enumeration adjs=adjacents(vertexOther);
            while(adjs.hasMoreElements()){
                Integer adjsOther=(Integer)adjs.nextElement();
                if(!visited.contains(adjsOther)){
                    explore.add(adjsOther);
                    visited.addElement(adjsOther);
                }
            }
        }
        while(!explore.isEmpty());
    }



    private Enumeration adjacents(Integer element) {
        Vector vertices = new Vector();
        for (int i = 0; i < vertexQuantity; i++) {
            if (edges[element.intValue()][i]) {
                vertices.addElement(new Integer(i));
            }
        }
        return vertices.elements();
    }

}
