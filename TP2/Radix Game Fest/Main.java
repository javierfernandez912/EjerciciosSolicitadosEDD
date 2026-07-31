import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("---Menu Radix Game Fest---");
            System.out.println("1 - Prueba de Sistema (carga 10 jugadores al azar y los muestra ordenados)");
            System.out.println("2 - Carga manual de jugadores");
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
                    Jugador[] jugadores = new Jugador[10];
                    for (int i = 0; i < jugadores.length; i++) {
                        int random = new Random().nextInt(99 - 10) + 10;
                        jugadores[i] = new Jugador("Jugador " + i, random);
                        System.out.println(jugadores[i]);
                    }
                    RadixSortJugadores.radixSort(jugadores);
                    System.out.println("-------------------------------------------");
                    System.out.println("Lista de jugadores en orden:");
                    for (int i = jugadores.length - 1; i > -1; i--) {
                        System.out.println(jugadores[i]);
                    }
                    break;
                }

                case 2: {

                    Jugador[] jugadores = new Jugador[10];

                    for (int i = 0; i < jugadores.length; i++) { 
                        String nombre;
                        int puntuacion;
                        System.out.println("Ingrese el nombre del jugador");
                        nombre = sc.nextLine();
                        while (nombre == null || nombre.trim().isEmpty()) {
                            System.out.println("Nombre no valido, ingresar nuevamente:");
                            nombre = sc.nextLine();
                        }
                        
                        System.out.println("Ingrese la puntuacion. No debe ser menor de 2 digitos");
                        while (!sc.hasNextInt()) {
                            System.out.println("Error. Ingrese una puntuacion valida:");
                            sc.next();
                        }
                        puntuacion = sc.nextInt();
                        
                        while (puntuacion < 10) {
                            System.out.println("Error. Ingrese una puntuacion valida (no puede ser menor de 2 digitos.):");
                            while (!sc.hasNextInt()) {
                                System.out.println("Error. Ingrese una puntuacion valida:");
                                sc.next();
                            }
                            puntuacion = sc.nextInt();
                        }
                        sc.nextLine();
                        
                        Jugador jugador = new Jugador(nombre, puntuacion);
                        jugadores[i] = jugador;
                        System.out.println("Jugador numero " + (i + 1) + " cargado. \n \n");
                    }

                    RadixSortJugadores.radixSort(jugadores);
                    System.out.println(" - - - Lista de jugadores en orden: - - - ");
                    for (int i = jugadores.length - 1; i > -1; i--) {
                        System.out.println(jugadores[i]);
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