/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.animales;

public class Main {

    public static void main(String[] args) {

        Animal[] animales = new Animal[4];

        animales[0] = new Perro();
        animales[1] = new Lobo();
        animales[2] = new Leon();
        animales[3] = new Gato();

        for (Animal animal : animales) {

            System.out.println("---------------------------");
            System.out.println("Nombre cientifico: "
                    + animal.getNombreCientifico());

            System.out.println("Sonido: "
                    + animal.getSonido());

            System.out.println("Alimento: "
                    + animal.getAlimentos());

            System.out.println("Habitat: "
                    + animal.getHabitat());

        }

    }

}