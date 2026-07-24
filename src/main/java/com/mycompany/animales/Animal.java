/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animales;

public abstract class Animal {

    protected String sonidos;
    protected String alimentos;
    protected String habitat;
    protected String nombreCientifico;

    public Animal(String sonidos, String alimentos,
            String habitat, String nombreCientifico) {

        this.sonidos = sonidos;
        this.alimentos = alimentos;
        this.habitat = habitat;
        this.nombreCientifico = nombreCientifico;

    }

    public abstract String getNombreCientifico();

    public abstract String getSonido();

    public abstract String getAlimentos();

    public abstract String getHabitat();

}