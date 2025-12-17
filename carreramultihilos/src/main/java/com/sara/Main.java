package com.sara;

// Estamos en los Juegos Olímpicos de Java. Existen 3 equipos competidores. Cada equipo tiene 3 corredores. En una carrera de relevos, el **Corredor 2** no puede comenzar hasta que el **Corredor 1** termine su tramo y le entregue el testigo. Sin embargo, el **Equipo Rojo** corre al mismo tiempo que el **Equipo Azul


public class Main {
    public static void main(String[] args) {
        Equipo equipoAzul = new Equipo("AZUL");
        Equipo equipoRojo = new Equipo("ROJO");

        equipoAzul.iniciarCarrera();
        equipoRojo.iniciarCarrera();
    }
}         
