/**
 * Clase Cliente: extiende Usuario.
 * El cliente tiene acceso restringido: solo puede ver su perfil.
 * No puede cambiar su contraseña directamente desde esta clase
 * (cambiarPassword() es protected y aquí no se expone públicamente).
 */
public class Cliente extends Usuario {

    private String membresia; // "básica", "premium", "vip"

    public Cliente(String nombre, String email, String password, String membresia) {
        super(nombre, email, password);
        this.membresia = membresia;
    }

    /**
     * El Cliente sobrescribe verPerfil() para incluir su membresía.
     * Polimorfismo: mismo método, diferente resultado.
     */
    @Override
    public String verPerfil() {
        return super.verPerfil() + " | Rol: Cliente | Membresía: " + membresia;
    }

    /**
     * El Cliente NO tiene método público para cambiar contraseña.
     * Encapsulamiento: cambiarPassword() sigue siendo protected,
     * el cliente debería contactar soporte para eso.
     */

    public String getMembresia() { return membresia; }
}
