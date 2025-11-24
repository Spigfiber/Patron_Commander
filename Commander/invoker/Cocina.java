package invoker;

import command.Command;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

// Invoker: Cocina que gestiona ordenes
public class Cocina {
    //Iterar y eliminar elementos de la cola
    private Queue<Order> cola = new LinkedList<>();
    private AtomicInteger siguienteId = new AtomicInteger(1);

    // Recibe una orden y devuelve su id
    public int recibirOrden(Command command) {
        int id = siguienteId.getAndIncrement();
        Order o = new Order(id, command);
        cola.add(o);
        System.out.println("Cocina: Orden recibida [" + id + "]" + command.getDescription());
        return id;
    }

    // Cancela una orden si aun no fue procesada
    public boolean cancelarOrden(int id) {
        Iterator<Order> it = ((LinkedList<Order>) cola).iterator();
        while (it.hasNext()) {
            Order o = it.next();
            if (o.getId() == id) {
                it.remove();
                System.out.println("Cocina: Orden [" + id + "] cancelada: " + o.getCommand().getDescription());
                return true;
            }
        }
        System.out.println("Cocina: No existe orden con id " + id + " o ya fue procesada.");
        return false;
    }

    // Modifica la orden reemplazando el Command antes de procesarla
    public boolean modificarOrden(int id, Command nuevoCommand) {
        for (Order o : cola) {
            if (o.getId() == id) {
                o.setCommand(nuevoCommand);
                System.out.println("Cocina: Orden [" + id + "] modificada a: " + nuevoCommand.getDescription());
                return true;
            }
        }
        System.out.println("Cocina: No existe orden con id " + id + " o ya fue procesada.");
        return false;
    }

    // Procesa la siguiente orden en la cola
    public void procesarSiguiente() {
        Order o = cola.poll();
        if (o == null) {
            System.out.println("Cocina: No hay órdenes en la cola.");
            return;
        }
        System.out.println("Cocina: Procesando orden [" + o.getId() + "] - " + o.getCommand().getDescription());
        o.getCommand().execute();
        System.out.println("Cocina: Orden [" + o.getId() + "] finalizada.\n");
    }

    // Procesa todas las ordenes pendientes
    public void procesarTodas() {
        while (!cola.isEmpty()) {
            procesarSiguiente();
        }
    }

    // Mostrar estado actual de la cola
    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("Cocina: Cola vacía.");
            return;
        }
        System.out.println("Cocina: Órdenes en cola:");
        for (Order o : cola) {
            System.out.println("[" + o.getId() + "] " + o.getCommand().getDescription());
        }
    }
}
