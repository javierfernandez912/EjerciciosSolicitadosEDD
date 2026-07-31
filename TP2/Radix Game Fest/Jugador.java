public class Jugador {
    private String nombre;
    private int puntuacion;

    public Jugador(String nom, int pun) {
        this.nombre = nom;
        this.puntuacion = pun;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getPuntuacion() {
        return this.puntuacion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuntuacion(int pun) {
        this.puntuacion = pun;
    }

    public String toString() {
        return this.nombre + ", Puntuacion: " + this.puntuacion;
    }
}
