package command;

// Interfaz para los comandos del sistema
public interface Command {
    void execute();
    String getDescription();
}
