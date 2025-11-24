package command;

import receivers.Exprimidor;

// comando concreto para exprimir jugo
public class ExprimirJugoCommand implements Command {
    private Exprimidor exprimidor;
    private String fruta;

    public ExprimirJugoCommand(Exprimidor exprimidor, String fruta) {
        this.exprimidor = exprimidor;
        this.fruta = fruta;
    }

    @Override
    public void execute() {
        exprimidor.exprimirJugo(fruta);
    }

    @Override
    public String getDescription() {
        return "Jugo (" + fruta + ")";
    }
}
