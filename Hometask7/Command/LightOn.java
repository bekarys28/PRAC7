package Hometask7.Command;

public class LightOn implements ICommand {

    Light l;

    public LightOn(Light l) {
        this.l = l;
    }

    public void execute() {
        l.on();
    }

    public void undo() {
        l.off();
    }
}