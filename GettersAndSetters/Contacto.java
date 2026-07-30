package GettersAndSetters;

public class Contacto {
    private String nombre;
    private String telefono;
    private String email;

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setTelefono(String telefono) {
        if (telefono != null && telefono.length() == 8 && telefono.matches("\\d+")) {
            this.telefono = telefono;
        } else {
            System.out.println("El teléfono debe tener exactamente 8 dígitos.");
        }
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("El email debe contener un '@'.");
        }
    }

    public void mostrarContacto() {
        System.out.println("Contacto: " + nombre + " | Tel: " + telefono + " | Email: " + email);
    }
}