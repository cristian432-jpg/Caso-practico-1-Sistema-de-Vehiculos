/**
 * Clase Admin: extiende Usuario.
 * El administrador puede cambiar su contraseña y ver todos los datos.
 * Agrega el atributo propio 'nivelAcceso' (private).
 */
public class Admin extends Usuario {

    private int nivelAcceso; // 1 = básico, 2 = intermedio, 3 = superadmin

    public Admin(String nombre, String email, String password, int nivelAcceso) {
        super(nombre, email, password); // Delega al constructor del padre
        this.nivelAcceso = nivelAcceso;
    }

    /**
     * El Admin puede ver todos sus datos incluyendo el nivel de acceso.
     * Sobrescribe verPerfil() para agregar más información.
     */
    @Override
    public String verPerfil() {
        return super.verPerfil() // Reutiliza el comportamiento del padre
                + " | Rol: Admin | Nivel de acceso: " + nivelAcceso;
    }

    /**
     * El Admin expone públicamente el cambio de contraseña
     * llamando al método protegido del padre.
     * Esto es el patrón: el hijo "eleva" la visibilidad controladamente.
     */
    public void actualizarPassword(String actual, String nueva) {
        System.out.println("[Admin] " + getNombre() + " solicita cambio de contraseña...");
        cambiarPassword(actual, nueva); // Accede al método protected del padre
    }

    /**
     * Funcionalidad exclusiva del Admin: ver datos de otro usuario.
     */
    public void verDatosDeUsuario(Usuario otroUsuario) {
        if (nivelAcceso >= 2) {
            System.out.println("[Admin] Consultando datos: " + otroUsuario.verPerfil());
        } else {
            System.out.println("[Admin] Nivel de acceso insuficiente para esta acción.");
        }
    }

    public int getNivelAcceso() { return nivelAcceso; }
}
