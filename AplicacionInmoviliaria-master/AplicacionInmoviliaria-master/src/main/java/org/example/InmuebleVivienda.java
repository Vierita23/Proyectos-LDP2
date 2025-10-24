package org.example;

/*
 * Clase que representa una vivienda, heredando de Inmueble.
 * Añade atributos adicionales como número de habitaciones y baños.
 */
public class InmuebleVivienda extends Inmueble {
    protected int numeroHabitaciones;
    protected int numeroBanos;

    /*
     * Constructor que inicializa una vivienda con sus características.
     */
    public InmuebleVivienda(int id, int area, String direccion, double valorM2, int hab, int banos) {
        super(id, area, direccion, valorM2);
        this.numeroHabitaciones = hab;
        this.numeroBanos = banos;
    }

    /*
     * Muestra la información general del inmueble y los datos específicos de vivienda.
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Habitaciones: " + numeroHabitaciones);
        System.out.println("Baños: " + numeroBanos);
    }
}
