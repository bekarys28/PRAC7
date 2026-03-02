package Practice7.Command;

public class Remote {

    private ICommand last;

    public void press(ICommand cmd) {
        cmd.execute();
        last = cmd;
    }

    public void undo() {
        if (last != null)
            last.undo();
    }
}