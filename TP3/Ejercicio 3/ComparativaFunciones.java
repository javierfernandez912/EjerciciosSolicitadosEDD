/*
 * CONCLUSIONES GENERALES Y COMPARATIVA (EJERCICIO 3)
 * Se realizaron 10 ejecuciones por cada metodo con un arreglo aleatorio
 * de 100 numeros enteros comprendidos entre 1000 y 9999 en una tabla de tamaño 200.
 * - Hashing Restas sucesivas: Promedio Colisiones = 51.1 | Comparaciones = 151.1
 * - Hashing Resto: Promedio Colisiones = 53.2 | Comparaciones = 153.2
 * - Medio cuadrado: Promedio Colisiones = 403.0 | Comparaciones = 503.0
 * 
 * Conclusiones: Restas sucesivas y Resto (o modulo) presentan un comportamiento
 * muy parecido
 * ofreciendo una cantidad de colisiones y comparaciones similar, mientras que,
 * el metodo de Medio Cuadrado, ofrece un promedio considerablemente mayor de
 * colisiones y comparaciones debido a que toma solo 2 digitos centrales y
 * muchos de estos se repiten, derivando en multiples resoluciones de colisiones
 * de forma secuencial.
 */
public class ComparativaFunciones{
    public static void main(String[] args) {
        System.out.println(9662 % 200);
    }
}