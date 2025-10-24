package org.example;

/*
 * Clase intermedia que representa una casa urbana.
 * Hereda de Casa y sirve como padre para:
 *  - CasaConjuntoCerrado
 *  - CasaIndependiente
 *
 * Esta clase existe para mantener una jerarquía clara y
 * permitir que las casas urbanas compartan comportamiento o
 * atributos en común en caso de ampliaciones futuras.
 */
public class CasaUrbana extends Casa {

    /*
     * Constructor de CasaUrbana.
     *
     * @param id Identificador del inmueble.
     * @param area Área en metros cuadrados.
     * @param direccion Dirección del inmueble.
     * @param valorM2 Valor por metro cuadrado
     * @param hab Número de habitaciones.
     * @param banos Número de baños.
     * @param pisos Número de pisos.
     *
     */
    public CasaUrbana(int id, int area, String direccion, double valorM2, int hab, int banos, int pisos) {
        super(id, area, direccion, valorM2, hab, banos, pisos); // Llamada al constructor de Casa
    }

    /*
     * Metodo mostrarInformacion() heredado que puede ser sobrescrito
     * por subclases si requieren agregar más datos específicos.
     * Por ahora reutiliza la implementación de la clase Casa.
     */
    @Override
    public void mostrarInformacion() {
        // Simplemente delegar al metodo de la superclase
        super.mostrarInformacion();
    }
}
