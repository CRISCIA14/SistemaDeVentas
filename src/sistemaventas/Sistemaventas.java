/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemaventas;

/**
 *
 * @author RICHARD
 */
public class Sistemaventas {

   
    public static void main(String[] args) {
        
        
        
        try {
            Producto p1 = new Electronico("E001", "Laptop Lenovo", 2500, 10, 100);
            if (p1.getPrecio() < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Se produjo un error inesperado: " + e.getMessage());
        } finally {
            System.out.println("Validación de producto finalizada.");
        }

        // Semana 7: Herencia, polimorfismo, interfaz, final
        Producto e1 = new Electronico("E001", "Laptop Lenovo", 2500, 10, 100);
        Producto r1 = new Ropa("R002", "Casaca Nike", 350, 20, "M");
        Producto p1 = new ProductoPromocional("P003", "Audífonos", 120, 15, 10);
        Producto a1 = new Alimento("A004", "Leche Gloria", 5, 50, 30);

        // Semana 9: Relación reflexiva
        e1.setProductoRelacionado(p1); // laptop relacionada con audífonos

        // Semana 11: Agregación y composición
        Vendedor vendedor = new Vendedor("Laura Bazán", "V001");
        Tienda tienda = new Tienda("MiTienda");

        tienda.agregarProducto(e1);
        tienda.agregarProducto(r1);
        tienda.agregarProducto(p1);
        tienda.agregarProducto(a1);

        tienda.mostrarProductos();

        Venta venta1 = new Venta("VTA001", vendedor);
        venta1.agregarLinea(new LineaVenta(e1, 1));
        venta1.agregarLinea(new LineaVenta(p1, 2));
        venta1.mostrarVenta();

        tienda.registrarVenta(venta1);

        System.out.println("Sistema ejecutado correctamente.");
    }
    
}
