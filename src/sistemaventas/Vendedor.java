/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public final class Vendedor {
    private final String nombre;
    private final String codigo;

    public Vendedor(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public void mostrarVendedor() {
        System.out.println("Vendedor: " + nombre + " | Código: " + codigo);
    }
}
