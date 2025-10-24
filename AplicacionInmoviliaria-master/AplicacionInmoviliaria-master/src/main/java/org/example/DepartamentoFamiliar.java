package org.example;

/*
 * Representa un departamento familiar con varias habitaciones.
 * Valor por m² fijo: 300.
 */
public class DepartamentoFamiliar extends Departamento {

    /*
     * Constructor del departamento familiar.
     */
    public DepartamentoFamiliar(int id, int area, String direccion, int hab, int banos, double admin) {
        super(id, area, direccion, 300, hab, banos, admin);
    }

    /*
     * Muestra información detallada del departamento familiar.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Departamento Familiar ---");
        super.mostrarInformacion();
    }
}
