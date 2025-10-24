package org.example;

/*
 * Representa un local comercial ubicado en un centro comercial.
 * Valor por m² fijo: 400.
 */
public class LocalComercial extends Local {
    private String centroComercial;

    /*
     * Constructor del local comercial.
     */
    public LocalComercial(int id, int area, String direccion, String localizacion, String centro) {
        super(id, area, direccion, 400, localizacion);
        this.centroComercial = centro;
    }

    /*
     * Muestra la información general y el centro comercial donde se ubica.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Local Comercial ---");
        super.mostrarInformacion();
        System.out.println("Centro Comercial: " + centroComercial);
    }
}
