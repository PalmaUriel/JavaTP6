/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author Uriss
 */
public class Main1 {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        Producto p1 = new Producto("A001", "Smartphone X", 2500.0, 15, CategoriaProducto.ELECTRONICA);
        inventario.agregarProducto(p1);
        Producto p2 = new Producto("A002", "Camiseta Algodon", 500.0, 50, CategoriaProducto.ROPA);
        inventario.agregarProducto(p2);
        Producto p3 = new Producto("A003", "Leche Entera", 150.5, 120, CategoriaProducto.ALIMENTOS);
        inventario.agregarProducto(p3);
        Producto p4 = new Producto("A004", "Mouse Inalambrico", 1800.0, 5, CategoriaProducto.ELECTRONICA);
        inventario.agregarProducto(p4);
        Producto p5 = new Producto("A005", "Silla de Oficina", 3500.0, 10, CategoriaProducto.HOGAR);
        inventario.agregarProducto(p5);
        Producto p6 = new Producto("A006", "Pantalon Jean", 1200.0, 30, CategoriaProducto.ROPA);
        inventario.agregarProducto(p6);


        inventario.listarProductos();

        System.out.println("3. Buscar producto por ID (A004):");
        inventario.buscarProductoPorId("A004").mostrarInfo();

        inventario.filtrarPorCategoria(CategoriaProducto.ROPA);

        System.out.println("5. Eliminar producto por ID (A003):");
        inventario.eliminarProducto("A003");
        inventario.listarProductos();

        System.out.println("6. Actualizar stock de A002 a 75:");
        inventario.actualizarStock("A002", 75);
        inventario.buscarProductoPorId("A002").mostrarInfo();

        System.out.println(" 7. Stock Total: " + inventario.obtenerTotalStock());

        System.out.println(" 8. Producto con mayor stock:");
        inventario.obtenerProductoConMayorStock().mostrarInfo();

        inventario.filtrarProductosPorPrecio(1000.0, 3000.0);

        inventario.mostrarCategoriasDisponibles();
    }

}
