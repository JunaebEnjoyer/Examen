package com.example.tiendafriky.modelo;

public class Videojuego extends Producto{
    private String clasificacion;
    private String genero;
    private String plataforma;

    public Videojuego() {
        setTipoProducto("Videojuego");
    }

    public Videojuego(int id, String nombre, int precio, int stock,
                      String clasificacion, String genero, String plataforma) {

        super(id, nombre, precio, stock, "Videojuego");

        this.clasificacion = clasificacion;
        this.genero = genero;
        this.plataforma = plataforma;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
}
