package GettersAndSetters;

public class Estudiante {
    private String carnet;
    private String nombre;
    private double promedio;

    public Estudiante(String carnet, String nombre) {
        this.carnet = carnet;
        this.nombre = nombre;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 100) {
            this.promedio = promedio;
        } else {
            System.out.println("El promedio debe estar entre 0 y 100.");
        }
    }

    public boolean esBecado() {
        return this.promedio >= 85;
    }
}