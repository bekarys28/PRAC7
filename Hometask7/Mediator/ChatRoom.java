package Hometask7.Mediator;

import java.util.*;

public class ChatRoom {

    private List<User> users = new ArrayList<>();

    public void add(User u) {
        users.add(u);
        notifyAllUsers(u.name + " joined");
    }

    public void send(String msg, User sender) {
        for (User u : users)
            if (u != sender)
                u.receive(msg);
    }

    private void notifyAllUsers(String msg) {
        for (User u : users)
            u.receive(msg);
    }
}