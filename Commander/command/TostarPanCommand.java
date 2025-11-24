package command;

import receivers.Tostadora;

/**
 * Command para tostar pan (receiver: Tostadora)
 */
public class TostarPanCommand implements Command {
    private Tostadora tostadora;
    private String tipoPan;

    public TostarPanCommand(Tostadora tostadora, String tipoPan) {
        this.tostadora = tostadora;
        this.tipoPan = tipoPan;
    }

    @Override
    public void execute() {
        tostadora.tostarPan(tipoPan);
    }

    @Override
    public String getDescription() {
        return "Pan tostado (" + tipoPan + ")";
    }
}
