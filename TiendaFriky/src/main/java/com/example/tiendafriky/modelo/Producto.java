package com.example.tiendafriky.modelo;

public abstract class Producto implements Vendible{

    private int id;
    private String nombre;
    private int precio;
    private int stock;
    private String tipoProducto;

    public Producto() {
    }

    public Producto(int id, String nombre, int precio, int stock, String tipoProducto) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.tipoProducto = tipoProducto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    @Override
    public boolean vender(int cantidad) {
        if (cantidad > 0) {
            if (cantidad <= stock) {
                stock = stock - cantidad;
                return true;
            }
        }
        return false;
    }
}
