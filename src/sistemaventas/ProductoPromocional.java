/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class ProductoPromocional extends Producto implements Descontable {
    private final double descuento;

    public ProductoPromocional(String codigo, String nombre, double precioBase, int stock, double descuento) {
        super(codigo, nombre, precioBase, stock);
        this.descuento = descuento;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        return precioBase - (precioBase * porcentaje / 100);
    }

    @Override
    public double calcularPrecioVenta() {
        return aplicarDescuento(descuento);
    }
}
