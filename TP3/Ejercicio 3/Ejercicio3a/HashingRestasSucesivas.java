public class HashingRestasSucesivas {
    private int[] table;
    private int comparaciones;
    private int colisiones;
    private int cantElementos;

    public HashingRestasSucesivas(int count) {
        table = new int[count];
        this.comparaciones = 0;
        this.colisiones = 0;
        this.cantElementos = 0;
    }

    public void addNumber(int value) {
        if (cantElementos == table.length) {
            System.out.println("Tabla llena.");
            return;
        }

        int place = getHashRestasSucesivas(value);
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
        int place = getHashRestasSucesivas(search);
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

    private int getHashRestasSucesivas(int value) {
        int tempValue = value;
        while (tempValue >= table.length) {
            tempValue = tempValue - table.length;
        }
        return tempValue; // metodo del resto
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
