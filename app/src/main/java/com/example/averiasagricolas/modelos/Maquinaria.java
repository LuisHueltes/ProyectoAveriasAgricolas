package com.example.averiasagricolas.modelos;

public class Maquinaria {
    private String id;
    private String nombre;
    private String tipo;
    private String marcaModelo;

    public Maquinaria() {
    }

    public Maquinaria(String nombre, String id, String tipo, String marcaModelo) {
        this.nombre = nombre;
        this.id = id;
        this.tipo = tipo;
        this.marcaModelo = marcaModelo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarcaModelo() {
        return marcaModelo;
    }

    public void setMarcaModelo(String marcaModelo) {
        this.marcaModelo = marcaModelo;
    }
}
