package com.example.tiendafriky.modelo;

public class Consola extends Producto {
    private String marca;
    private String modelo;
    private String almacenamiento;

    public Consola() {
        setTipoProducto("Consola");
    }

    public Consola(int id, String nombre, int precio, int stock,
                   String marca, String modelo, String almacenamiento) {

        super(id, nombre, precio, stock, "Consola");

        this.marca = marca;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }
}
