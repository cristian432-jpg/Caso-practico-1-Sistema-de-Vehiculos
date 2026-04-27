/**
 * Clase Auto: extiende Vehiculo.
 * Agrega el atributo propio 'numeroDePuertas' (private, solo accesible aquí).
 */
public class Auto extends Vehiculo {

    // Atributo propio de Auto: private, encapsulado completamente
    private int numeroDePuertas;

    public Auto(String marca, String modelo, int numeroDePuertas) {
        super(marca, modelo); // Llama al constructor del padre
        this.numeroDePuertas = numeroDePuertas;
    }

    /**
     * Sobrescritura de acelerar() — polimorfismo en acción.
     * El Auto acelera suave y progresivamente.
     */
    @Override
    public void acelerar() {
        velocidad += 20; // Los autos aceleran con moderación
        System.out.println("[Auto] " + marca + " " + modelo
                + " acelera suavemente. Velocidad actual: " + velocidad + " km/h");
    }

    // Getter del atributo propio
    public int getNumeroDePuertas() { return numeroDePuertas; }

    @Override
    public String toString() {
        return super.toString() + " | Puertas: " + numeroDePuertas;
    }
}
