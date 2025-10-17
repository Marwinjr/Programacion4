// Archivo: src/com/jardinsecreto/modelo/Producto.java
package com.jardinsecreto.modelo;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precioCosto;
    private int stock;

    // --- Constructores, Getters y Setters ---
    // (Puedes generarlos automáticamente en NetBeans: clic derecho -> Insert Code)

    public Producto() {}

    public Producto(int id, String nombre, String descripcion, double precioCosto, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioCosto = precioCosto;
        this.stock = stock;
    }

    // Getters y Setters...

    @Override
    public String toString() {
        return "Producto [ID=" + id + ", Nombre=" + nombre + ", Descripción=" + descripcion + 
               ", Costo=$" + precioCosto + ", Stock=" + stock + "]";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPrecioCosto() { return precioCosto; }
    public void setPrecioCosto(double precioCosto) { this.precioCosto = precioCosto; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}