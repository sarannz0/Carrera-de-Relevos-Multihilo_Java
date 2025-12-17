package com.sara;

import java.util.Random;

public class Corredor implements Runnable {
    private String corredor;

    public String getNombre() {
        return corredor;
    }
    public Corredor(String corredor) {
        this.corredor = corredor;
    }

    @Override
    public void run() {
        try {
            System.out.println(this.corredor + " comenzaste a correeeeer!");

            Thread.sleep(new Random().nextInt(3000) + 1000);
            System.out.println(this.corredor + " termino su carrera, siguienteee");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}


