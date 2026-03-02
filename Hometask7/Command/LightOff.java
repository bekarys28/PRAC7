package Hometask7.Command;

public class LightOff implements ICommand {

    Light l;

    public LightOff(Light l) {
        this.l = l;
    }

    public void execute() {
        l.off();
    }

    public void undo() {
        l.on();
    }
}