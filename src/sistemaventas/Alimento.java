/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class Alimento extends Producto {

    public Alimento(String codigo, String nombre, double precioBase, int stock, int diasVencimiento) {
        super(codigo, nombre, precioBase, stock);
    }

    @Override
    public double calcularPrecioVenta() {
        return precioBase; // sin recargo
    }
}
