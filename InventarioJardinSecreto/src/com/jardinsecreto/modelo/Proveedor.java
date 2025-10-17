// Archivo: src/com/jardinsecreto/modelo/Proveedor.java
package com.jardinsecreto.modelo;

public class Proveedor {
    private int id;
    private String nombreEmpresa;
    private String contacto;
    private String telefono;

    // Constructor vacío
    public Proveedor() {}

    // Constructor con todos los campos
    public Proveedor(int id, String nombreEmpresa, String contacto, String telefono) {
        this.id = id;
        this.nombreEmpresa = nombreEmpresa;
        this.contacto = contacto;
        this.telefono = telefono;
    }

    // --- Getters y Setters ---
    // (Puedes generarlos con clic derecho -> Insert Code... -> Getter and Setter...)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Proveedor [ID=" + id + ", Empresa=" + nombreEmpresa + ", Contacto=" + contacto + ", Teléfono=" + telefono + "]";
    }
}