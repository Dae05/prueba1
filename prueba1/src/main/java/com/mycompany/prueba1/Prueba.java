/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prueba1.prueba1.src.main.java.com.mycompany.prueba1;

/**
 *
 * @author david
 */
public class Prueba {

    public static void main(String[] args) {
        ImpNomCant valores = new ImpNomCant("David", 22);
        printCuenta(valores.getNombre(), valores.getCantidad());
    }
    private static void printCuenta(String nombre, double cantidad){
        System.out.println("Nombre: " + nombre);
        System.out.println("Número: " + cantidad);
    }
}
