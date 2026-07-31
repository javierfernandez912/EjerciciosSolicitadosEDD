public class HashingMedioCuadrado {
    private int[] table;
    private int comparaciones;
    private int colisiones;
    private int cantElementos;

    public HashingMedioCuadrado(int count) {
        table = new int[count];
        this.comparaciones = 0;
        this.colisiones = 0;
        this.cantElementos = 0;
    }

    public void addSequential(int value) {
        if (cantElementos == table.length) {
            System.out.println("Tabla llena.");
            return;
        }

        int place = getHashMedioCuadrado(value);
        comparaciones++;
        while (table[place] != 0) {
            colisiones++;
            place = getNextPlace(place);
            comparaciones++;
        }

        table[place] = value;
        cantElementos++;
    }

    public int searchSequential(int search) {
        int place = getHashMedioCuadrado(search);
        int init = place;

        while (table[place] != 0) {
            if (table[place] == search) {
                return place;
            }
            place = getNextPlace(place);

            if (place == init) {
                return -1;
            }
        }
        return -1;
    }

    private int getHashMedioCuadrado(int value) { // importante: el metodo esta hecho para que no de errores a partir
                                                  // de numeros de 4 digitos, por lo que si se prueba con numeros
                                                  // menores, puede lanzar excepciones de indices no existentes del
                                                  // string.
        value = value * value; // saca el cuadrado de la clave
        String valor = String.valueOf(value); // pasa el cuadrado a un string
        String dosValores = valor.substring(2, 4); // agarra el tercer y cuarto digito del String
        int digitos = Integer.parseInt(dosValores); // convierte el tercer y cuarto digito en numeros enteros
        return digitos % table.length; // retorna la clave hash (tercer y cuarto digito de la clave).
    }

    private int getNextPlace(int place) {
        place++;
        if (place == table.length)
            place = 0;
        return place;
    }

    public int getColisiones() {
        return this.colisiones;
    }

    public int getComparaciones() {
        return this.comparaciones;
    }

    public void resetComparaciones() {
        comparaciones = 0;
    }

    public int getCantElementos() {
        return this.cantElementos;
    }

}