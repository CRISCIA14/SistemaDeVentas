/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class Electronico extends Producto {
    private final double garantia;

    public Electronico(String codigo, String nombre, double precioBase, int stock, double garantia) {
        super(codigo, nombre, precioBase, stock);
        this.garantia = garantia;
    }

    @Override
    public double calcularPrecioVenta() {
        return precioBase + (precioBase * 0.10) + garantia; // 10% adicional + garantía
    }
}
