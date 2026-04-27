/**
 * Clase Camion: extiende Vehiculo.
 * Atributo propio: 'capacidadToneladas' (private).
 */
public class Camion extends Vehiculo {

    private int capacidadToneladas;

    public Camion(String marca, String modelo, int capacidadToneladas) {
        super(marca, modelo);
        this.capacidadToneladas = capacidadToneladas;
    }

    /**
     * El Camión acelera de forma lenta y pesada.
     */
    @Override
    public void acelerar() {
        velocidad += 10; // Los camiones aceleran más despacio por su peso
        System.out.println("[Camión] " + marca + " " + modelo
                + " acelera pesado y lento. Velocidad: " + velocidad + " km/h"
                + " | Carga máx: " + capacidadToneladas + " ton");
    }

    public int getCapacidadToneladas() { return capacidadToneladas; }

    @Override
    public String toString() {
        return super.toString() + " | Capacidad: " + capacidadToneladas + " ton";
    }
}
