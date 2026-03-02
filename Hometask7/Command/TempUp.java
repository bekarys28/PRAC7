package Hometask7.Command;

public class TempUp implements ICommand {

    Thermostat t;

    public TempUp(Thermostat t) {
        this.t = t;
    }

    public void execute() {
        t.up();
    }

    public void undo() {
        t.down();
    }
}