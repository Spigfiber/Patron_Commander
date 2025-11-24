package app;

import receivers.Cafetera;
import receivers.Tostadora;
import receivers.Exprimidor;
import invoker.Cocina;
import client.Mesero;
import command.PrepararCafeCommand;
import command.TostarPanCommand;
import command.ExprimirJugoCommand;

public class Main {
    public static void main(String[] args) {
        // Receivers
        Cafetera cafetera = new Cafetera();
        Tostadora tostadora = new Tostadora();
        Exprimidor exprimidor = new Exprimidor();

        // Cocina y mesero. 
        Cocina cocina = new Cocina();
        Mesero mesero = new Mesero(cocina);

        // Mesero toma varias ordenes
        int id1 = mesero.tomarOrden(new PrepararCafeCommand(cafetera, "espresso"));     // id 1
        int id2 = mesero.tomarOrden(new TostarPanCommand(tostadora, "baguette"));       // id 2
        int id3 = mesero.tomarOrden(new ExprimirJugoCommand(exprimidor, "naranja"));    // id 3

        System.out.println();
        mesero.verCola();

        // Modificar la orden 2 antes de procesarla
        System.out.println("\nModificando orden 2 a pan integral");
        mesero.modificarOrden(id2, new TostarPanCommand(tostadora, "integral"));

        // Cancelar la orden 3 antes de prepararla
        System.out.println("\nCancelando orden 3 ");
        mesero.cancelarOrden(id3);

        System.out.println();
        mesero.verCola();

        // Procesar la primera orden 
        System.out.println("\nCocina procesa la siguiente orden");
        mesero.pedirProcesarSiguiente();

        // Procesar todas las restantes
        System.out.println("Procesando todo lo restante");
        mesero.pedirProcesarTodas();

        // Intento de cancelar una ya procesada
        System.out.println("Intento cancelar orden 1 (ya procesada)");
        mesero.cancelarOrden(id1);
    }
}
