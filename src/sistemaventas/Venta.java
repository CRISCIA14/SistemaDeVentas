/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

import java.util.ArrayList;

public class Venta {
    private final String codigo;
    private final Vendedor vendedor;
    private final ArrayList<LineaVenta> lineas;
    private double total;

    public Venta(String codigo, Vendedor vendedor) {
        this.codigo = codigo;
        this.vendedor = vendedor;
        this.lineas = new ArrayList<>();
        this.total = 0;
    }

    public void agregarLinea(LineaVenta linea) {
        lineas.add(linea);
        total += linea.calcularSubtotal();
    }

    public void mostrarVenta() {
        System.out.println("=== Venta " + codigo + " ===");
        vendedor.mostrarVendedor();
        for (LineaVenta l : lineas) {
            l.mostrarLinea();
        }
        System.out.println("Total de venta: " + total);
        System.out.println("=====================\n");
    }
}