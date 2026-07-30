package GettersAndSetters;

public class Curso {
    private String nombreCurso;
    private double nota1, nota2, nota3;

    public Curso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    private boolean esNotaValida(double nota) {
        return nota >= 0 && nota <= 100;
    }

    public void setNotas(double nota1, double nota2, double nota3) {
        if (esNotaValida(nota1) && esNotaValida(nota2) && esNotaValida(nota3)) {
            this.nota1 = nota1;
            this.nota2 = nota2;
            this.nota3 = nota3;
        } else {
            System.out.println("Todas las notas deben estar entre 0 y 100.");
        }
    }

    public double promedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String estado() {
        return promedio() >= 61 ? "Aprobado" : "Reprobado";
    }
}