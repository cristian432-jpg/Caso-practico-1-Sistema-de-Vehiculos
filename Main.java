/**
 * Caso Práctico 1: Sistema de Vehículos
 *
 * Demuestra herencia y polimorfismo: los tres tipos de vehículo
 * son tratados como Vehiculo[], pero cada uno ejecuta su propio acelerar().
 */
public class Main {

    /**
     * Crea varios vehículos y llama a acelerar() de forma polimórfica.
     * Aunque el arreglo es de tipo Vehiculo, Java ejecuta el método
     * correcto según el objeto real en tiempo de ejecución.
     */
    public static void probarVehiculos() {
        System.out.println("=================================================");
        System.out.println("       SISTEMA DE VEHÍCULOS - Polimorfismo       ");
        System.out.println("=================================================\n");

        // Instanciamos tipos concretos pero los guardamos como Vehiculo
        Vehiculo[] flota = {
            new Auto("Toyota", "Corolla", 4),
            new Auto("Ford", "Mustang", 2),
            new Moto("Honda", "CBR600", false),
            new Moto("Harley-Davidson", "Sportster", true),
            new Camion("Volvo", "FH16", 25),
        };

        // Polimorfismo: mismo llamado, distinto comportamiento según tipo real
        System.out.println("--- Primera acelerada ---");
        for (Vehiculo v : flota) {
            v.acelerar(); // Java decide qué acelerar() usar en tiempo de ejecución
        }

        System.out.println("\n--- Segunda acelerada (acumulamos velocidad) ---");
        for (Vehiculo v : flota) {
            v.acelerar();
        }

        System.out.println("\n--- Estado final de la flota ---");
        for (Vehiculo v : flota) {
            System.out.println("  " + v); // Llama a toString() de cada subclase
        }

        // Acceso a atributo propio de Auto (requiere cast explícito)
        System.out.println("\n--- Acceso a atributos específicos (con cast) ---");
        Auto miAuto = (Auto) flota[0];
        System.out.println("El " + miAuto.getModelo()
                + " tiene " + miAuto.getNumeroDePuertas() + " puertas.");

        Camion miCamion = (Camion) flota[4];
        System.out.println("El camión " + miCamion.getMarca()
                + " carga hasta " + miCamion.getCapacidadToneladas() + " toneladas.");
    }

    public static void main(String[] args) {
        probarVehiculos();
    }
}
