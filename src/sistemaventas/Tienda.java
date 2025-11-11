/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

import java.util.ArrayList;

public class Tienda {
    private final String nombre;
    private final ArrayList<Producto> productos;
        private final ArrayList<Venta> ventas;

    public Tienda(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void registrarVenta(Venta v) {
        ventas.add(v);
    }

    public void mostrarProductos() {
        System.out.println("Productos disponibles en " + nombre + ":");
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("Precio venta: " + p.calcularPrecioVenta());
            if (p.getProductoRelacionado() != null) {
                System.out.println(" → Producto relacionado: " + p.getProductoRelacionado().nombre);
            }
            System.out.println("---------------------");
        }
    }
}