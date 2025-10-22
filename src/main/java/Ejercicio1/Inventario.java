/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio1;

/**
 *
 * @author Uriss
 */
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos; 

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        if (buscarProductoPorId(p.getId()) != null) {
            System.out.println("Error: Producto con ID " + p.getId() + " ya existe.");
            return;
        }
        this.productos.add(p);
        System.out.println(" Producto agregado: " + p.getId());
    }

    public void listarProductos() {
        System.out.println("\nLISTADO COMPLETO DE PRODUCTOS");
        for (Producto p : productos) {
            p.mostrarInfo();
        }
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
    
    public boolean eliminarProducto(String id) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            this.productos.remove(p);
            return true;
        }
        return false;
    }

    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
            return true;
        }
        return false;
    }

    public void filtrarPorCategoria(CategoriaProducto categoria) {
        System.out.println("\nPRODUCTOS EN " + categoria.name() + "");
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                p.mostrarInfo();
            }
        }
    }

    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }

    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        
        Producto mayorStock = productos.get(0);
        for (Producto p : productos) {
            if (p.getCantidad() > mayorStock.getCantidad()) {
                mayorStock = p;
            }
        }
        return mayorStock;
    }

    public void filtrarProductosPorPrecio(double min, double max) {
        System.out.println("\nPRODUCTOS CON PRECIO ENTRE $" + min + " y $" + max);
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                p.mostrarInfo();
            }
        }
    }

    public void mostrarCategoriasDisponibles() {
        System.out.println("\nCATEGORIAS DISPONIBLES CON DESCRIPCION ");
        for (CategoriaProducto cat : CategoriaProducto.values()) {
            System.out.println(" -> " + cat.name() + ": " + cat.getDescripcion());
        }
    }
}