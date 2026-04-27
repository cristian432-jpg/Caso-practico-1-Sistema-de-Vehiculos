/**
 * Clase principal — Caso Práctico 2: Sistema de Usuarios
 *
 * Demuestra encapsulamiento, herencia y polimorfismo entre Admin y Cliente.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("    SISTEMA DE USUARIOS - Herencia y Acceso      ");
        System.out.println("=================================================\n");

        // Instanciamos un Admin y dos Clientes
        Admin admin = new Admin("Carlos López", "carlos@admin.com", "admin123", 2);
        Cliente cliente1 = new Cliente("María García", "maria@mail.com", "pass456", "premium");
        Cliente cliente2 = new Cliente("Pedro Ruiz", "pedro@mail.com", "pass789", "básica");

        // ---- Polimorfismo: los tratamos como Usuario pero verPerfil() varía ----
        System.out.println("--- Perfiles (polimorfismo en verPerfil) ---");
        Usuario[] usuarios = { admin, cliente1, cliente2 };
        for (Usuario u : usuarios) {
            System.out.println(u.verPerfil()); // Cada clase imprime distinto
        }

        // ---- Encapsulamiento: Admin puede cambiar su contraseña ----
        System.out.println("\n--- Cambio de contraseña (Admin) ---");
        admin.actualizarPassword("admin123", "nuevoAdmin999");
        admin.actualizarPassword("equivocada", "otraClave"); // Debería fallar

        // ---- El Admin puede consultar datos de otros usuarios ----
        System.out.println("\n--- Admin consultando datos de Cliente ---");
        admin.verDatosDeUsuario(cliente1);

        // ---- El Cliente NO puede cambiar contraseña directamente ----
        System.out.println("\n--- Restricciones del Cliente ---");
        System.out.println("El cliente " + cliente1.getNombre()
                + " solo puede ver su perfil:");
        System.out.println(cliente1.verPerfil());
        // cliente1.cambiarPassword(...) → Error de compilación: método protected

        // ---- Acceso a atributos propios con cast ----
        System.out.println("\n--- Atributos específicos de cada rol ---");
        System.out.println("Nivel de acceso del admin: " + admin.getNivelAcceso());
        System.out.println("Membresía de " + cliente2.getNombre()
                + ": " + cliente2.getMembresia());

        System.out.println("\n=================================================");
        System.out.println("Conceptos aplicados:");
        System.out.println("  private    → nombre, email, password en Usuario");
        System.out.println("  protected  → cambiarPassword(), getNombre(), getEmail()");
        System.out.println("  public     → verPerfil(), actualizarPassword() en Admin");
        System.out.println("  herencia   → Admin y Cliente extienden Usuario");
        System.out.println("  polimorfismo → verPerfil() distinto según tipo real");
        System.out.println("=================================================");
    }
}
