package com.sara;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;


public class Equipo {
    private String nombre;
    private ExecutorService organizador;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.organizador = Executors.newSingleThreadExecutor();
    }

    public void iniciarCarrera() {
        System.out.println("Tu equipoooooo "+ nombre + " esta en la linea de meta!!!");
        Corredor c1 = new Corredor(nombre + "- 1");
        Corredor c2 = new Corredor(nombre + "- 2");
        Corredor c3 = new Corredor(nombre + "- 3");

        organizador.execute(c1);
        organizador.execute(c2);
        organizador.execute(c3);

        organizador.shutdown();
    }

    public void run() {

    }

}

