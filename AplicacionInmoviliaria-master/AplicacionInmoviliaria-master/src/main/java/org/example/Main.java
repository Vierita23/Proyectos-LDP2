package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * Clase principal del programa.
 * Aquí se crean diferentes objetos de inmuebles y se muestra su información.
 */
public class Main {
    public static void main(String[] args) {

        // Crear una casa rural y mostrar sus datos
        CasaRural casaRural = new CasaRural(1, 250, "Vía a la montaña", 4, 3, 2, 20, 1800);
        casaRural.mostrarInformacion();

        // Crear una casa en conjunto cerrado
        CasaConjuntoCerrado casaConjunto = new CasaConjuntoCerrado(2, 180, "Calle 10 #5-20", 3, 2, 2, 250000, true);
        casaConjunto.mostrarInformacion();

        // Crear una casa independiente
        CasaIndependiente casaIndep = new CasaIndependiente(3, 220, "Av. Los Olivos 45", 4, 3, 2);
        casaIndep.mostrarInformacion();

        // Crear un apartaestudio
        Apartaestudio aparta = new Apartaestudio(4, 50, "Calle 30 #15-10", 150000);
        aparta.mostrarInformacion();

        // Crear un departamento familiar
        DepartamentoFamiliar depFam = new DepartamentoFamiliar(5, 120, "Calle 9 #22-10", 3, 2, 200000);
        depFam.mostrarInformacion();

        // Crear un local comercial
        LocalComercial localCom = new LocalComercial(6, 90, "Centro Av. Bolívar", "Calle", "Plaza Mall");
        localCom.mostrarInformacion();

        // Crear una oficina del gobierno
        Oficina oficina = new Oficina(7, 100, "Av. República 22", "Interno", true);
        oficina.mostrarInformacion();

        // Crear una nueva Casa Rural
        CasaRural casaRural2 = new CasaRural(8, 300, "Ruta del Sol, Km 15", 5, 4, 2, 35, 2100);
        casaRural2.mostrarInformacion();

        // Crear un nuevo Departamento Familiar
        DepartamentoFamiliar depFam2 = new DepartamentoFamiliar(9, 150, "Av. Libertad 123", 4, 3, 220000);
        depFam2.mostrarInformacion();

        // Crear una nueva Oficina (no gubernamental)
        Oficina oficina2 = new Oficina(10, 85, "Edificio Central, Piso 5", "Calle", false);
        oficina2.mostrarInformacion();
    }
}