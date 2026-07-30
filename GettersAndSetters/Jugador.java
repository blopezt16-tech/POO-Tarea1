package GettersAndSetters;

public class Jugador {
    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntajeActual = 0;
        this.puntajeMaximo = 0;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje >= 0) {
            this.puntajeActual = nuevoPuntaje;
            if (this.puntajeActual > this.puntajeMaximo) {
                this.puntajeMaximo = this.puntajeActual;
                System.out.println("¡Nuevo récord de puntaje máximo!");
            }
        } else {
            System.out.println("El puntaje actual no puede ser negativo.");
        }
    }
    
    public int getPuntajeActual() { return puntajeActual; }
    public int getPuntajeMaximo() { return puntajeMaximo; }
}