package GettersAndSetters;

public class Termometro {
    private double celsius;

    public void setCelsius(double celsius) {
        if (celsius >= -273.15) {
            this.celsius = celsius;
        } else {
            System.out.println("Error: La temperatura no puede ser menor al cero absoluto (-273.15 °C).");
        }
    }

    public double getFahrenheit() {
        return (celsius * 9/5) + 32;
    }
}