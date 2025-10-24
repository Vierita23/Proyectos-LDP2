package org.example;

/*
 * Representa una casa urbana independiente.
 * No tiene valor de administración ni áreas comunes.
 */
public class CasaIndependiente extends CasaUrbana {

    /*
     * Constructor que inicializa la casa con valor fijo de 400 por m².
     */
    public CasaIndependiente(int id, int area, String direccion, int hab, int banos, int pisos) {
        super(id, area, direccion, 400, hab, banos, pisos);
    }

    /*
     * Muestra la información detallada de la casa independiente.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Casa Independiente ---");
        super.mostrarInformacion();
    }
}
