/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class Ropa extends Producto {

    public Ropa(String codigo, String nombre, double precioBase, int stock, String talla) {
        super(codigo, nombre, precioBase, stock);
    }

    @Override
    public double calcularPrecioVenta() {
        return precioBase * 1.05; // 5% adicional
    }
}
