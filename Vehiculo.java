/**
 * Clase base que representa un Vehículo genérico.
 * Los atributos son 'protected' para que las clases hijas puedan acceder
 * directamente sin necesidad de getters, pero no sean accesibles desde fuera.
 */
public abstract class Vehiculo {

    // Atributos protected: visibles en subclases, no en otras clases
    protected String marca;
    protected String modelo;
    protected int velocidad; // velocidad actual en km/h

    /**
     * Constructor de la clase base.
     * Es 'public' para que cualquier clase pueda instanciar vehículos.
     */
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0; // Toda vehículo empieza detenido
    }

    /**
     * Método que será sobrescrito por cada subclase (polimorfismo).
     * Se declara aquí para poder tratarlos de forma genérica.
     */
    public void acelerar() {
        System.out.println("[Vehículo] Acelerando de forma genérica...");
    }

    // ---- Getters públicos para consultar los atributos desde fuera ----
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getVelocidad() { return velocidad; }

    /**
     * Retorna información básica del vehículo.
     */
    @Override
    public String toString() {
        return marca + " " + modelo + " | Velocidad: " + velocidad + " km/h";
    }
}
