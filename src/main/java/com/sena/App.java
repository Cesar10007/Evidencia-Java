package com.sena;

import java.util.ArrayList;

public class App {

  public static void main(String[] args) {

    Aprendiz aprendiz1 = new Aprendiz("5238409182", "Juan Pérez", "juan@gmail.com", 25);
    Aprendiz aprendiz2 = new Aprendiz("987654321", "María Gómez", "maria@gmail.com", 22);
    Aprendiz aprendiz3 = new Aprendiz("456789123", "Carlos López", "carlos@gmail.com", 28);

    ArrayList<Aprendiz> ficha = new ArrayList<>();
    ficha.add(aprendiz1);
    ficha.add(aprendiz2);
    ficha.add(aprendiz3);

    for (Aprendiz aprendiz : ficha) {
      System.out.println(aprendiz.presentarse());
    }

    aprendiz1.setCorreo("esteban891@outlook.com");

    System.out.println("Información actualizada de aprendiz1: " + aprendiz1.presentarse());

    try {
      aprendiz2.setCorreo("mariagmail.com");
    } catch (IllegalArgumentException e) {
      System.out.println("Error al actualizar correo de aprendiz2: " + e.getMessage());
    }

  }

}
