/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class LineaVenta {
    private final Producto producto;
    private final int cantidad;

    public LineaVenta(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.calcularPrecioVenta() * cantidad;
    }

    public void mostrarLinea() {
        producto.mostrarInfo();
        System.out.println("Cantidad: " + cantidad + " | Subtotal: " + calcularSubtotal());
    }
}
