/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tareafinaljavafx;

/**
 *
 * @author alumno
 */
public class Pedido {
    private String hamburguesa;
    private String pan;
    private String extras;
    private String precio;

    public Pedido(String hamburguesa, String pan, String extras, String precio) {
        this.hamburguesa = hamburguesa;
        this.pan = pan;
        this.extras = extras;
        this.precio = precio;
    }

    public String getHamburguesa() {
        return hamburguesa;
    }

    public String getPan() {
        return pan;
    }

    public String getExtras() {
        return extras;
    }

    public String getPrecio() {
        return precio;
    }
    
    
}
