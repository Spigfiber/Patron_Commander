package command;

import receivers.Cafetera;

// comando concreto para preparar cafe
public class PrepararCafeCommand implements Command {
    private Cafetera cafetera;
    private String tipo;

    public PrepararCafeCommand(Cafetera cafetera, String tipo) {
        this.cafetera = cafetera;
        this.tipo = tipo;
    }

    @Override
    public void execute() {
        cafetera.prepararCafe(tipo);
    }

    @Override
    public String getDescription() {
        return "Café (" + tipo + ")";
    }
}
