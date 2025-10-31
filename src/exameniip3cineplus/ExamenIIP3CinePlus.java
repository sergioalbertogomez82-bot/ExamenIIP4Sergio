/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exameniip3cineplus;

import java.util.Scanner;

/**
 *
 * @author alopezorozco
 */
public class ExamenIIP3CinePlus {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // declaramos un objeto de tipo Scanner
        Scanner scanner = new Scanner(System.in);

        // creamos un objeto de tipo ControlBoletos
        ControlBoletos control = new ControlBoletos();

        // centinela para controlar el bucle
        int bandera = 1;

        int categoria;
        int cantidadBV;

        do {

            System.out.print("Escribe la categoría de la película (1 a 5)");
            categoria = scanner.nextInt();

            System.out.print("Escribe la cantidad de boletos vendidos: ");
            cantidadBV = scanner.nextInt();

            // registramos la venta
            control.registrarVenta(categoria, cantidadBV);

            System.out.print("\n Para capturar otra venta (1), para salir (2): ");
            bandera = scanner.nextInt();

        } while (bandera == 1);

        System.out.println("#### CORTE DE VENTAS ####");

        control.imprimirCorteDelDia();

        System.exit(0);
    }

}
