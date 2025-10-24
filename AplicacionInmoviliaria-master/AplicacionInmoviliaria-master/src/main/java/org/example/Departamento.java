package org.example;

/*
 * Clase base para departamentos (familiares o apartaestudios).
 * Contiene valor de administración como atributo adicional.
 */
public class Departamento extends InmuebleVivienda {
    protected double valorAdministracion;

    /*
     * Constructor que define los datos principales de un departamento.
     */
    public Departamento(int id, int area, String direccion, double valorM2, int hab, int banos, double admin) {
        super(id, area, direccion, valorM2, hab, banos);
        this.valorAdministracion = admin;
    }

    /*
     * Muestra información general e incluye el valor de administración.
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Valor Administración: $" + valorAdministracion);
    }
}
