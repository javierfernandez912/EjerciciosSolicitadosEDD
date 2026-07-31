import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;
        int[] enteros; // vector original
        int [] aux; //aca los vectores modificados por los distintos quicksorts.
        boolean vectorCargado = false;

        int n = 0;
        System.out.println("Ingrese la cantidad de elementos que tendra el vector. No debe ser menor de 1");
        while (!sc.hasNextInt()) {
            System.out.println("Error. Ingrese una puntuacion valida:");
            sc.next();
        }
        n = sc.nextInt();

        while (n < 1) {
            System.out.println("Error. Ingrese una cantidad valida (no puede ser menor de 1.):");
            while (!sc.hasNextInt()) {
                System.out.println("Error. Ingrese una cantidad valida:");
                sc.next();
            }
            n = sc.nextInt();
        }
        sc.nextLine();
        enteros = new int[n];
        aux = new int[n];

        for (int i = 0; i < enteros.length; i++) {
            int num;
            System.out.println("Ingrese un numero");
            while (!sc.hasNextInt()) {
                System.out.println("Error. Ingrese un numero valido:");
                sc.next();
            }
            num = sc.nextInt();
            sc.nextLine();
            enteros[i] = num;
        }
        vectorCargado = true;

        System.out.println("Vector cargado correctamente: ");
        for (int num : enteros) {
            System.out.print(num + " ");
        }
        aux = enteros;
        System.out.println();

        do {

            System.out.println("- - - Menu ejercicio 8 (QuickSort) - - -");
            System.out.println("1 - Ordenar con QuickSort primer elemento");
            System.out.println("2 - Ordenar con QuickSort ultimo elemento");
            System.out.println("3 - Ordenar con QuickSort mediana entre primer, medio y ultimo elemento");
            System.out.println("4 - Ordenar con QuickSort con dos pivotes cualesquiera");
            System.out.println("0 - Salir");
            System.out.println("Ingrese una opcion:");
            while (!sc.hasNextInt()) {
                System.out.println("Error: Ingrese un número válido");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {

                case 1: {
                    if (vectorCargado) {
                        System.out.println("- - - Ordenando con QuickSort primer elemento - - -\n");
                        Ejercicio8a.quickSort(aux);
                        System.out.println("Vector ordenado: ");
                        for (int num : aux) {
                            System.out.print(num + " ");
                        }
                        System.out.println();
                        aux = enteros;
                    } else {
                        System.out.println("No existe un vector cargado.");
                    }

                    break;
                }

                case 2: {
                    if (vectorCargado) {
                        System.out.println("- - - Ordenando con QuickSort ultimo elemento - - -\n");
                        Ejercicio8b.quickSort(aux);
                        System.out.println("Vector ordenado: ");
                        for (int num : aux) {
                            System.out.print(num + " ");
                        }
                        System.out.println();
                        aux = enteros;
                    } else {
                        System.out.println("No existe un vector cargado.");
                    }

                    break;
                }

                case 3: {
                    if (vectorCargado) {
                        System.out.println("- - - Ordenando con QuickSort mediana entre primer, medio y ultimo elemento - - -\n");
                        Ejercicio8c.quickSort(aux);
                        System.out.println("Vector ordenado: ");
                        for (int num : aux) {
                            System.out.print(num + " ");
                        }
                        System.out.println();
                        aux = enteros;
                    } else {
                        System.out.println("No existe un vector cargado.");
                    }

                    break;
                }

                case 4: {
                    if (vectorCargado) {
                        System.out.println("- - - Ordenando con QuickSort con dos pivotes cualesquiera  - - -\n");
                        Ejercicio8d.quickSort(aux);
                        System.out.println("Vector ordenado: ");
                        for (int num : aux) {
                            System.out.print(num + " ");
                        }
                        System.out.println();
                        aux = enteros;
                    } else {
                        System.out.println("No existe un vector cargado.");
                    }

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
