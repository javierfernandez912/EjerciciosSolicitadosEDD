import java.util.Random;
import java.util.Scanner;

public class MenuRestasSucesivas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        // se define el tamaño de la tabla Hash (200 para almacenar los 100 elementos de
        // forma sobrada)
        int tamanioTabla = 200;
        HashingRestasSucesivas tablaHash = new HashingRestasSucesivas(tamanioTabla);

        int[] enteros; // vector original de prueba
        boolean vectorCargado = false;

        // carga inicial del vector con 100 numeros aleatorios entre 1000 y 9999
        int n = 100;
        enteros = new int[n];
        Random rand = new Random();

        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = rand.nextInt(9000) + 1000; // Genera entre 1000 y 9999
        }
        vectorCargado = true;

        System.out.println("Vector de 100 elementos aleatorios generado correctamente.");
        System.out.println();

        do {
            System.out.println("- - - Menu Hashing Restas Sucesivas - - -");
            System.out.println("1 - Cargar los 100 elementos en la Tabla Hash");
            System.out.println("2 - Insertar un elemento manualmente");
            System.out.println("3 - Buscar un elemento en la Tabla Hash");
            System.out.println("4 - Mostrar metricas (Colisiones, Comparaciones y Cantidad de Elementos)");
            System.out.println("0 - Salir");
            System.out.println("Ingrese una opcion:");

            while (!sc.hasNextInt()) {
                System.out.println("Error: Ingrese un numero valido");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1: {
                    if (vectorCargado) {
                        System.out.println("- - - Cargando 100 elementos en la Tabla Hash - - -\n");
                        for (int num : enteros) {
                            tablaHash.addNumber(num);
                        }
                        System.out.println("Elementos cargados exitosamente.");
                        System.out.println("Total elementos actual: " + tablaHash.getCantElementos());
                        System.out.println();
                        vectorCargado = false;
                    } else {
                        System.out.println("No existe un vector cargado.");
                    }
                    break;
                }

                case 2: {
                    int num;
                    System.out.println("Ingrese un numero a insertar (debe ser mayor a 0):");
                    while (!sc.hasNextInt()) {
                        System.out.println("Error. Ingrese un numero válido:");
                        sc.next();
                    }
                    num = sc.nextInt();
                    sc.nextLine();

                    while (num <= 0) {
                        System.out.println("Error. Ingrese un numero mayor a 0:");
                        while (!sc.hasNextInt()) {
                            System.out.println("Error. Ingrese un numero válido:");
                            sc.next();
                        }
                        num = sc.nextInt();
                        sc.nextLine();
                    }

                    tablaHash.addNumber(num);
                    System.out.println("Elemento " + num + " insertado correctamente.\n");
                    break;
                }

                case 3: {
                    int busqueda;
                    System.out.println("Ingrese el numero a buscar:");
                    while (!sc.hasNextInt()) {
                        System.out.println("Error. Ingrese un numero valido:");
                        sc.next();
                    }
                    busqueda = sc.nextInt();
                    sc.nextLine();

                    int pos = tablaHash.searchSequential(busqueda);
                    if (pos != -1) {
                        System.out.println("Elemento " + busqueda + " encontrado en la posición: " + pos + "\n");
                    } else {
                        System.out.println("Elemento " + busqueda + " no se encuentra en la tabla.\n");
                    }
                    break;
                }

                case 4: {
                    System.out.println("- - - Métricas de la Tabla Hash - - -");
                    System.out.println("Cantidad de elementos almacenados: " + tablaHash.getCantElementos());
                    System.out.println("Colisiones registradas: " + tablaHash.getColisiones());
                    System.out.println("Comparaciones realizadas: " + tablaHash.getComparaciones());
                    System.out.println();
                    break;
                }

                case 0: {
                    System.out.println("Saliendo...");
                    sc.close();
                    break;
                }

                default: {
                    System.out.println("Opcion no valida");
                    break;
                }
            }
        } while (opcion != 0);

    }
}

/*
 * Analisis de funcion adecuada
 * 10 pruebas realizadas generando 100 numeros al azar comprendidos entre 1000 y
 * 9999, dentro de una tabla hash de tamaño 200.
 * 
 * 
 * suma colisiones 45 + 51 + 50 + 32 + 88 + 48 + 59 + 61 + 43 + 34
 * promedio colisiones = 51.1
 * suma comparaciones 145 + 151 + 150 + 132 + 188 + 148 + 159 + 161 + 143 + 134
 * promedio comparaciones = 151.1
 * 
 */