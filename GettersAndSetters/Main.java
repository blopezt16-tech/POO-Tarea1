package GettersAndSetters;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Persona ---");
        Personas p = new Personas("Juan", "Pérez", -5); // Probará la validación de edad
        
        System.out.println("\n--- 2. Producto ---");
        Producto prod = new Producto("A01", "Laptop", 5000, 10);
        prod.vender(12); // Fallará por falta de stock
        prod.vender(5);  // Tendrá éxito
        
        System.out.println("\n--- 3. CuentaBancaria ---");
        CuentaBancaria cuenta = new CuentaBancaria("Maria", 1000, 1234);
        cuenta.retirar(200, 0000); // PIN incorrecto
        cuenta.retirar(200, 1234); // PIN correcto
        
        System.out.println("\n--- 4. Curso ---");
        Curso curso = new Curso("Programación");
        curso.setNotas(70, 80, 60);
        System.out.println("Promedio: " + curso.promedio() + " - Estado: " + curso.estado());
        
        System.out.println("\n--- 5. Estudiante ---");
        Estudiante est = new Estudiante("2024001", "Carlos");
        est.setPromedio(88);
        System.out.println("¿Es becado? " + est.esBecado());
        
        System.out.println("\n--- 6. Termometro ---");
        Termometro term = new Termometro();
        term.setCelsius(25);
        System.out.println("Fahrenheit: " + term.getFahrenheit());
        
        System.out.println("\n--- 7. Reloj ---");
        Reloj reloj = new Reloj();
        reloj.setHora(14); reloj.setMinuto(5); reloj.setSegundo(9);
        System.out.println("Hora: " + reloj.mostrarHora());
        
        System.out.println("\n--- 8. Contacto ---");
        Contacto contacto = new Contacto();
        contacto.setNombre("Ana"); contacto.setTelefono("12345678"); contacto.setEmail("ana@correo.com");
        contacto.mostrarContacto();
        
        System.out.println("\n--- 9. Jugador ---");
        Jugador jugador = new Jugador("Gamer1");
        jugador.actualizarPuntaje(100);
        jugador.actualizarPuntaje(250); // Marcará nuevo récord
        
        System.out.println("\n--- 10. Factura ---");
        Factura factura = new Factura();
        factura.setCodigoFactura("F-100");
        factura.setDescripcion("Monitor");
        factura.setCantidad(2);
        factura.setPrecioUnitario(1500);
        factura.mostrarFactura();
    }
}