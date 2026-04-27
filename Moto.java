/**
 * Clase Moto: extiende Vehiculo.
 * Atributo propio: 'tieneSidecar' (private).
 */
public class Moto extends Vehiculo {

    private boolean tieneSidecar;

    public Moto(String marca, String modelo, boolean tieneSidecar) {
        super(marca, modelo);
        this.tieneSidecar = tieneSidecar;
    }

    /**
     * La Moto acelera de forma ágil y rápida.
     */
    @Override
    public void acelerar() {
        velocidad += 40; // Las motos ganan velocidad más rápido
        System.out.println("[Moto] " + marca + " " + modelo
                + " acelera ágil y rápido! Velocidad: " + velocidad + " km/h"
                + (tieneSidecar ? " (con sidecar, un poco más lento)" : ""));
    }

    public boolean isTieneSidecar() { return tieneSidecar; }

    @Override
    public String toString() {
        return super.toString() + " | Sidecar: " + (tieneSidecar ? "Sí" : "No");
    }
}
