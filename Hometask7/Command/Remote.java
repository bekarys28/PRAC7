package Hometask7.Command;

import java.util.Stack;

public class Remote {

    private Stack<ICommand> history = new Stack<>();

    public void press(ICommand c) {
        c.execute();
        history.push(c);
    }

    public void undo() {
        if (!history.isEmpty())
            history.pop().undo();
    }
}