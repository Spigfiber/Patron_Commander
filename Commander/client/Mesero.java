package client;

import command.Command;
import invoker.Cocina;

// Cliente: Mesero que interactúa con la Cocina (invoker)
public class Mesero {
    private Cocina cocina;

    public Mesero(Cocina cocina) {
        this.cocina = cocina;
    }

    public int tomarOrden(Command c) {
        return cocina.recibirOrden(c);
    }

    public boolean cancelarOrden(int id) {
        return cocina.cancelarOrden(id);
    }

    public boolean modificarOrden(int id, Command nuevoCommand) {
        return cocina.modificarOrden(id, nuevoCommand);
    }

    public void pedirProcesarSiguiente() {
        cocina.procesarSiguiente();
    }

    public void pedirProcesarTodas() {
        cocina.procesarTodas();
    }

    public void verCola() {
        cocina.mostrarCola();
    }
}
