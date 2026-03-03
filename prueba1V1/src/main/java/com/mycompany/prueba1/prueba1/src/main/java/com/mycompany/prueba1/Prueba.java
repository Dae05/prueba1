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
        ImpNomCant.printCuenta(valores.getNombre(), valores.getCantidad());
    }
}
