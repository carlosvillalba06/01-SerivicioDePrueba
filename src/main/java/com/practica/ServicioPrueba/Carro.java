package com.practica.ServicioPrueba;

public class Carro {
    private int id;
    private String modelo;
    private double precio;

    public Carro() {
    }

    public Carro(int id, String modelo, double precio) {
        this.id = id;
        this.modelo = modelo;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
