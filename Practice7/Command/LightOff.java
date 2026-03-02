package Practice7.Command;

public class LightOff implements ICommand {

    private Light light;

    public LightOff(Light l) {
        light = l;
    }

    public void execute() {
        light.off();
    }

    public void undo() {
        light.on();
    }
}