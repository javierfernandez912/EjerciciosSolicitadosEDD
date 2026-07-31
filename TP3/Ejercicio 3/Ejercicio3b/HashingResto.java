public class HashingResto {
    private int[] table;
    private int comparaciones;
    private int colisiones;
    private int cantElementos;
    public HashingResto(int count){
        table=new int[count];
        this.comparaciones = 0;
        this.colisiones = 0;
        this.cantElementos = 0;
    }
    public void addSequential(int value){
        if (cantElementos == table.length) {
            System.out.println("Tabla llena.");
            return;
        }


        int place=getHashModulo(value);
        comparaciones++;
        if(table[place]!=0){
            do{
                colisiones++;
                place=getNextPlace(place);
                comparaciones++;
            }while(table[place]!=0);
        }
        table[place]=value;
        cantElementos++;
    }



    public int searchSequential(int search){
        int place = getHashModulo(search);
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

   

    private int getHashModulo(int value){
        return value % table.length; // metodo del resto
    }

    
    private int getNextPlace(int place){
        place++;
        if(place == table.length)
            place=0;
        return place;
    }


    public int getColisiones(){
        return this.colisiones;
    }

    public int getComparaciones(){
        return this.comparaciones;
    }

    public void resetComparaciones(){
        comparaciones = 0;
    }

    public int getCantElementos(){
        return this.cantElementos;
    }

}
