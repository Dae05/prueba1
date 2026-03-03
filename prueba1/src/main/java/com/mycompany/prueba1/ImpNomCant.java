package com.mycompany.prueba1.prueba1.src.main.java.com.mycompany.prueba1;

/**
 * @author Alejandro
 */
public class ImpNomCant {
    private String nombre;
    private double cantidad;


    public ImpNomCant(String nombre, double cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
}
