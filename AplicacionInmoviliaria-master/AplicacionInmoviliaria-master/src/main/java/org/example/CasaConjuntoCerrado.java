package org.example;

/*
 * Representa una casa dentro de un conjunto cerrado.
 * Añade información sobre el valor de administración y áreas comunes.
 */
public class CasaConjuntoCerrado extends CasaUrbana {
    private double valorAdministracion;
    private boolean tieneAreasComunes;

    /*
     * Constructor de casa en conjunto cerrado.
     * Valor por m² fijo: 350.
     */
    public CasaConjuntoCerrado(int id, int area, String direccion, int hab, int banos, int pisos,
                               double valorAdmin, boolean areasComunes) {
        super(id, area, direccion, 350, hab, banos, pisos);
        this.valorAdministracion = valorAdmin;
        this.tieneAreasComunes = areasComunes;
    }

    /*
     * Muestra los datos generales y los específicos del conjunto cerrado.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Casa en Conjunto Cerrado ---");
        super.mostrarInformacion();
        System.out.println("Valor Administración: $" + valorAdministracion);
        System.out.println("Incluye Áreas Comunes: " + (tieneAreasComunes ? "Sí" : "No"));
    }
}
