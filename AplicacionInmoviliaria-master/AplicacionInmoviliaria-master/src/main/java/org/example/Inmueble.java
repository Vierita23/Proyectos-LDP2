package org.example;

// Clase base para todos los inmuebles
/*
 * Clase base que representa un inmueble genérico.
 * Contiene atributos comunes a todos los tipos de inmuebles
 * como identificador, área, dirección y valor por metro cuadrado.
 */
public class Inmueble {
    // Identificador del inmueble
    protected int idInmobiliario;
    // Área en metros cuadrados
    protected int area;
    // Dirección o ubicación del inmueble
    protected String direccion;
    // Valor del metro cuadrado según tipo de inmueble
    protected double valorMetroCuadrado;

    /*
     * Constructor que inicializa los valores principales de un inmueble.
     * @param idInmobiliario Identificador único
     * @param area Tamaño del inmueble en metros cuadrados
     * @param direccion Dirección donde se ubica
     * @param valorMetroCuadrado Precio por metro cuadrado
     */
    public Inmueble(int idInmobiliario, int area, String direccion, double valorMetroCuadrado) {
        this.idInmobiliario = idInmobiliario;
        this.area = area;
        this.direccion = direccion;
        this.valorMetroCuadrado = valorMetroCuadrado;
    }

    /*
     * Metodo que calcula el valor total del inmueble multiplicando
     * el área por el valor del metro cuadrado.
     */
    public double calcularValorInmueble() {
        return area * valorMetroCuadrado;
    }

    /*
     * Muestra la información general del inmueble, incluyendo
     * su identificador, área, dirección y valor total.
     */
    public void mostrarInformacion() {
        System.out.println("ID Inmobiliario: " + idInmobiliario);
        System.out.println("Área: " + area + " m²");
        System.out.println("Dirección: " + direccion);
        System.out.println("Valor por m²: $" + valorMetroCuadrado);
        System.out.println("Valor total: $" + calcularValorInmueble());
    }
}
