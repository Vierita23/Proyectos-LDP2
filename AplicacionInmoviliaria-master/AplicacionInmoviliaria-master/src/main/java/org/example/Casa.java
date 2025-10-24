package org.example;

/*
 * Clase base para representar una casa (rural o urbana).
 * Incluye el atributo cantidad de pisos.
 */
public class Casa extends InmuebleVivienda {
    protected int cantidadPisos;

    /*
     * Constructor que recibe la información básica de la casa.
     */
    public Casa(int id, int area, String direccion, double valorM2, int hab, int banos, int pisos) {
        super(id, area, direccion, valorM2, hab, banos);
        this.cantidadPisos = pisos;
    }

    /*
     * Muestra información general de vivienda y agrega los pisos de la casa.
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Pisos: " + cantidadPisos);
    }
}
