import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BTree arbolB = null;
        final int ARIDAD = 5; // aridad 5 como vimos durante la cursada
        
        int opcion = 0;

        do {
            System.out.println("\n=================================");
            System.out.println("- - - Menú Arbol B (Aridad " + ARIDAD + ") - - -\n");
            System.out.println("1. Crear Arbol B");
            System.out.println("2. Insertar clave");
            System.out.println("3. Borrar clave");
            System.out.println("4. Buscar clave");
            System.out.println("5. Mostrar Arbol por niveles");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    arbolB = new BTree(ARIDAD);
                    System.out.println("Arbol B creado exitosamente con aridad " + ARIDAD + ".");
                    break;

                case 2:
                    if (arbolB == null) {
                        System.out.println("Primero debe crear el arbol (Opcion 1).");
                    } else {
                        System.out.print("Ingrese la clave a insertar: ");
                        String claveInsertar = scanner.nextLine().trim();
                        if (!claveInsertar.isEmpty()) {
                            arbolB.addKey(claveInsertar);
                            System.out.println("Clave '" + claveInsertar + "' insertada correctamente.");
                        } else {
                            System.out.println("La clave no puede estar vacia.");
                        }
                    }
                    break;

                case 3:
                    if (arbolB == null) {
                        System.out.println("Primero debe crear el arbol (Opcion 1).");
                    } else {
                        System.out.print("Ingrese la clave a borrar: ");
                        String claveBorrar = scanner.nextLine().trim();
                        boolean borrado = arbolB.deleteKey(claveBorrar);
                        if (borrado) {
                            System.out.println("La clave '" + claveBorrar + "' fue eliminada correctamente.");
                        } else {
                            System.out.println("La clave '" + claveBorrar + "' no se encontro en el arbol.");
                        }
                    }
                    break;

                case 4:
                    if (arbolB == null) {
                        System.out.println("Primero debe crear el arbol (Opcion 1).");
                    } else {
                        System.out.print("Ingrese la clave a buscar: ");
                        String claveBuscar = scanner.nextLine().trim();
                        boolean encontrado = arbolB.searchKey(claveBuscar);
                        if (encontrado) {
                            System.out.println("La clave '" + claveBuscar + "' existe en el arbol.");
                        } else {
                            System.out.println("La clave '" + claveBuscar + "' NO se encuentra en el arbol.");
                        }
                    }
                    break;

                case 5:
                    if (arbolB == null || arbolB.root == null) {
                        System.out.println("El arbol esta vacio o no ha sido creado.");
                    } else {
                        System.out.println("\n- - - Contenido del arbol - - -");
                        Transversal recorrido = new Transversal(arbolB);
                        int contadorNodos = 1;
                        
                        while (recorrido.hasMoreElements()) {
                            BNode nodo = (BNode) recorrido.nextElement();
                            Keys clavesNodo = nodo.getData();
                            
                            System.out.print("Nodo " + contadorNodos + " [ ");
                            for (int i = 0; i < clavesNodo.size; i++) {
                                System.out.print(clavesNodo.keyAt(i) + (i < clavesNodo.size - 1 ? ", " : ""));
                            }
                            System.out.println(" ]");
                            contadorNodos++;
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    scanner.close();
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 6);

        scanner.close();
    }
}