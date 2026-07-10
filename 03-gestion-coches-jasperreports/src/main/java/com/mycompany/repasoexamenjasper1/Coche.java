/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.repasoexamenjasper1;

/**
 *
 * @author recio
 */
public class Coche {
    private int idcoche;
    private String marca;
    private String modelo;
    private String imagen;

    public Coche(int idcoche, String marca, String modelo, String imagen) {
        this.idcoche = idcoche;
        this.marca = marca;
        this.modelo = modelo;
        this.imagen = imagen;
    }

    public int getIdcoche() {
        return idcoche;
    }

    public void setIdcoche(int idcoche) {
        this.idcoche = idcoche;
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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "Coche{" + "idcoche=" + idcoche + ", marca=" + marca + ", modelo=" + modelo + ", imagen=" + imagen + '}';
    }
    
    public String[] toArrayString(){
        String[] a = {""+idcoche, marca, modelo, imagen};
        
        return a;
    }
}
