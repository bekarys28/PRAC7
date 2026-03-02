package Hometask7.Command;

public class DoorOpen implements ICommand {

    private Door d;

    public DoorOpen(Door d) {
        this.d = d;
    }

    public void execute() {
        d.open();
    }

    public void undo() {
        d.close();
    }
}