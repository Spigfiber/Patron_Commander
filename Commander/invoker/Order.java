package invoker;

import command.Command;

//orden que contiene un id y un comando
public class Order {
    private int id;
    private Command command;

    public Order(int id, Command command) {
        this.id = id;
        this.command = command;
    }

    public int getId() { return id; }
    public Command getCommand() { return command; }
    public void setCommand(Command command) { this.command = command; }
}
