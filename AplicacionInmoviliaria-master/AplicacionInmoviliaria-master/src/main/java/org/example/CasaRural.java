package org.example;

/*
 * Representa una casa rural, que incluye distancia a la capital
 * y altitud sobre el nivel del mar como atributos adicionales.
 */
public class CasaRural extends Casa {
    private int distanciaCapital;
    private int altitud;

    /*
     * Constructor para inicializar una casa rural.
     * El valor por m² es fijo: 200.
     */
    public CasaRural(int id, int area, String direccion, int hab, int banos, int pisos, int distancia, int altitud) {
        super(id, area, direccion, 200, hab, banos, pisos);
        this.distanciaCapital = distancia;
        this.altitud = altitud;
    }

    /*
     * Muestra toda la información de la casa rural, incluyendo sus atributos propios.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Casa Rural ---");
        super.mostrarInformacion();
        System.out.println("Distancia a la capital: " + distanciaCapital + " km");
        System.out.println("Altitud: " + altitud + " msnm");
    }
}
