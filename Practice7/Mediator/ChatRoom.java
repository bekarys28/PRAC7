package Practice7.Mediator;

import java.util.*;

public class ChatRoom implements Mediator {

    private List<User> users = new ArrayList<>();

    public void add(User u) {
        users.add(u);
    }

    public void send(String msg, User sender) {
        for (User u : users)
            if (u != sender)
                u.receive(msg);
    }
}