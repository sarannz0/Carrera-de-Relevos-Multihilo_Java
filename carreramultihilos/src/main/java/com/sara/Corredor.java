package com.sara;

public class Corredor extends Thread {
    String nombre;
    Corredor anterior;
    int distancia;

    public Corredor(String nombre, Corredor anterior) {
        this.nombre = nombre;
        this.anterior = anterior;

        this.distancia = 500 + (int) (Math.random() * 1501);

    }

    public void run() {

        if (anterior != null)
            System.out.println("CORREDOR!!" + nombre +" puedes comenzar tu carrera...");

    }

    public void correr() {
        
    }


}
