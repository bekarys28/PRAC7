package Practice7.Command;

public class LightOn implements ICommand {

    private Light light;

    public LightOn(Light l) {
        light = l;
    }

    public void execute() {
        light.on();
    }

    public void undo() {
        light.off();
    }
}