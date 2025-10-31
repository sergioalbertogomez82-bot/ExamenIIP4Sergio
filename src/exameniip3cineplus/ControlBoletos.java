/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exameniip3cineplus;

/**
 *
 * @author alopezorozco
 */
public class ControlBoletos {

    //declaración de campos
    private int estrenos;
    private int infantil;
    private int comedia;
    private int accion;
    private int terror;
    private int totalBVendidos;
    private int totalVentasR;

    public void registrarVenta(int categoria, int cantidadBV) {
        // sumamos las categorías correspondientes a la categoría dada
        if (categoria == 1) {
            estrenos++;
        } else if (categoria == 2) {
            infantil++;
        } else if (categoria == 3) {
            comedia++;
        } else if (categoria == 4) {
            accion++;
        } else {
            terror++;
        }

        //sumamos de 1 en 1 las ventas registradas
        totalVentasR++;

        //calculamos el total de boletos vendidos
        totalBVendidos = totalBVendidos + cantidadBV;
    }

    public void imprimirCorteDelDia() {
        System.out.println("\nVentas por categoría");

        System.out.println("\nEstreno: " + estrenos);
        System.out.println("Infantil:  " + infantil);
        System.out.println("Comedia:  " + comedia);
        System.out.println("Accion:  " + accion);
        System.out.println("Terror:  " + terror);

        System.out.println("\nTotal de ventas registradas: " + totalVentasR);

        System.out.println("\nTotal de boletos vendidos en el día: " + totalBVendidos);
    }

}
