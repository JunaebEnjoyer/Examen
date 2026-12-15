package com.example.tiendafriky.modelo;

public class Accesorio extends Producto{
    private String marca;
    private String tipoAccesorio;
    private String compatibilidad;

    public Accesorio() {
        setTipoProducto("Accesorio");
    }

    public Accesorio(int id, String nombre, int precio, int stock,
                     String marca, String tipoAccesorio, String compatibilidad) {

        super(id, nombre, precio, stock, "Accesorio");

        this.marca = marca;
        this.tipoAccesorio = tipoAccesorio;
        this.compatibilidad = compatibilidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipoAccesorio() {
        return tipoAccesorio;
    }

    public void setTipoAccesorio(String tipoAccesorio) {
        this.tipoAccesorio = tipoAccesorio;
    }

    public String getCompatibilidad() {
        return compatibilidad;
    }

    public void setCompatibilidad(String compatibilidad) {
        this.compatibilidad = compatibilidad;
    }
}
