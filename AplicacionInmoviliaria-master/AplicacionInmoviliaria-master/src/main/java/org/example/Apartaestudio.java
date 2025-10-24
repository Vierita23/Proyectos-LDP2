package org.example;

/*
 * Representa un apartaestudio, el cual tiene una sola habitación.
 * Valor por m² fijo: 200.
 */
public class Apartaestudio extends Departamento {

    /*
     * Constructor del apartaestudio.
     * Solo tiene 1 habitación y 1 baño.
     */
    public Apartaestudio(int id, int area, String direccion, double admin) {
        super(id, area, direccion, 200, 1, 1, admin);
    }

    /*
     * Muestra la información específica del apartaestudio.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Apartaestudio ---");
        super.mostrarInformacion();
    }
}
