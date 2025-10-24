package org.example;

/*
 * Clase base para los locales (comerciales u oficinas).
 * Incluye el tipo de localización: interno o calle.
 */
public class Local extends Inmueble {
    protected String tipoLocalizacion;

    /*
     * Constructor de un local genérico.
     */
    public Local(int id, int area, String direccion, double valorM2, String localizacion) {
        super(id, area, direccion, valorM2);
        this.tipoLocalizacion = localizacion;
    }

    /*
     * Muestra la información general del local.
     */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Localización: " + tipoLocalizacion);
    }
}
