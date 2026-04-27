/**
 * Clase base Usuario — Caso Práctico 2: Sistema de Usuarios
 *
 * Encapsulamiento:
 *  - 'private':   nombre, email, password → solo accesibles dentro de esta clase
 *  - 'protected': cambiarPassword() → visible en subclases, no desde fuera
 *  - 'public':    verPerfil(), getters básicos → accesibles desde cualquier lugar
 */
public class Usuario {

    // Atributos PRIVATE: máximo encapsulamiento
    private String nombre;
    private String email;
    private String password; // Nunca se expone directamente

    public Usuario(String nombre, String email, String password) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    }

    /**
     * Método PÚBLICO: cualquier clase puede ver el perfil básico.
     * Solo expone nombre y email, nunca la contraseña.
     */
    public String verPerfil() {
        return "Nombre: " + nombre + " | Email: " + email;
    }

    /**
     * Método PROTECTED: solo las subclases pueden cambiar la contraseña.
     * No está disponible directamente desde fuera de la jerarquía.
     */
    protected void cambiarPassword(String actual, String nueva) {
        if (this.password.equals(actual)) {
            this.password = nueva;
            System.out.println("[Usuario] Contraseña actualizada correctamente.");
        } else {
            System.out.println("[Usuario] Error: la contraseña actual no coincide.");
        }
    }

    // Getters PROTEGIDOS: las subclases pueden leer nombre y email
    protected String getNombre() { return nombre; }
    protected String getEmail() { return email; }
}
