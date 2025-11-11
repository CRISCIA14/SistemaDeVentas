/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public abstract class Producto {
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    // Relación reflexiva: un producto puede tener otro relacionado (ej. accesorio)
    protected Producto productoRelacionado;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Método abstracto → se redefine en las subclases
    public abstract double calcularPrecioVenta();

    public void mostrarInfo() {
        System.out.println("Código: " + codigo + " | Nombre: " + nombre +
                " | Precio base: " + precioBase + " | Stock: " + stock);
    }

    public void setProductoRelacionado(Producto productoRelacionado) {
        this.productoRelacionado = productoRelacionado;
    }

    public Producto getProductoRelacionado() {
        return productoRelacionado;
    }

    int getPrecio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
