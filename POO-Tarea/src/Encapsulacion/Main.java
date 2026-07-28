package Encapsulacion;

public class Main {
    public static void main(String[] args) {

  
        System.out.println("===== 1) PERSONA =====");
        Persona p1 = new Persona("Ana", "Gómez", 22);
        Persona p2 = new Persona("Luis", "Pérez", 35);
        Persona p3 = new Persona("Marta", "Ruiz", 19);
        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
        System.out.println();

        
        System.out.println("===== 2) RECTÁNGULO =====");
        Rectangulo r1 = new Rectangulo(5, 10);
        Rectangulo r2 = new Rectangulo(8, 4);
        System.out.printf("Rectángulo 1 -> Área: %.2f | Perímetro: %.2f%n", r1.area(), r1.perimetro());
        System.out.printf("Rectángulo 2 -> Área: %.2f | Perímetro: %.2f%n", r2.area(), r2.perimetro());
        if (r1.area() > r2.area()) {
            System.out.println("El Rectángulo 1 tiene mayor área.");
        } else if (r2.area() > r1.area()) {
            System.out.println("El Rectángulo 2 tiene mayor área.");
        } else {
            System.out.println("Ambos rectángulos tienen la misma área.");
        }
        System.out.println();

        System.out.println("===== 3) PRODUCTO =====");
        Producto prod1 = new Producto("P001", "Teclado mecánico", 50.0);
        Producto prod2 = new Producto("P002", "Monitor 24\"", 200.0);
        System.out.println("Antes del descuento:");
        prod1.mostrar();
        prod2.mostrar();
        prod1.aplicarDescuento(10); 
        prod2.aplicarDescuento(25); 
        System.out.println("Después del descuento:");
        prod1.mostrar();
        prod2.mostrar();
        System.out.println();


        System.out.println("===== 4) CUENTA =====");
        Cuenta cuenta = new Cuenta("Carlos Fernández", 100.0);
        cuenta.depositar(50);
        cuenta.retirar(30);
        cuenta.retirar(1000); 
        cuenta.depositar(-20); 
        cuenta.mostrarSaldo();
        System.out.println();

    
        System.out.println("===== 5) LIBRO =====");
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 471);
        Libro libro2 = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        Libro libro3 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863);
        Libro[] libros = { libro1, libro2, libro3 };
        for (Libro l : libros) {
            String estado = l.esLargo() ? "ES largo (más de 300 páginas)" : "NO es largo";
            System.out.println(l.getTitulo() + " (" + l.getPaginas() + " págs) -> " + estado);
        }
        System.out.println();

     
        System.out.println("===== 6) CALCULADORA =====");
        Calculadora calc = new Calculadora();
        double a = 10, b = 5;
        System.out.println("a = " + a + " | b = " + b);
        System.out.println("Suma: " + calc.sumar(a, b));
        System.out.println("Resta: " + calc.restar(a, b));
        System.out.println("Multiplicación: " + calc.multiplicar(a, b));
        System.out.println("División: " + calc.dividir(a, b));
        System.out.println("División entre cero:");
        calc.dividir(a, 0); 
        System.out.println();

       
        System.out.println("===== 7) FECHA =====");
        Fecha f1 = new Fecha(15, 8, 2025);
        Fecha f2 = new Fecha(32, 1, 2025);  
        Fecha f3 = new Fecha(10, 13, 2025); 
        Fecha[] fechas = { f1, f2, f3 };
        for (Fecha f : fechas) {
            String estado = f.esValida() ? "VÁLIDA" : "NO VÁLIDA";
            System.out.println(f.toStringFecha() + " -> " + estado);
        }
    }
}
