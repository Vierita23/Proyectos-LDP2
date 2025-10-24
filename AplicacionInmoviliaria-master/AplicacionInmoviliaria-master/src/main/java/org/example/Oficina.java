package org.example;

/*
 * Representa una oficina, la cual puede ser o no del gobierno.
 * Valor por m² fijo: 450.
 */
public class Oficina extends Local {
    private boolean esGobierno;

    /*
     * Constructor de la clase Oficina.
     */
    public Oficina(int id, int area, String direccion, String localizacion, boolean gobierno) {
        super(id, area, direccion, 450, localizacion);
        this.esGobierno = gobierno;
    }

    /*
     * Muestra información general y si pertenece al gobierno o no.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Oficina ---");
        super.mostrarInformacion();
        System.out.println("Es del Gobierno: " + (esGobierno ? "Sí" : "No"));
    }
}
