package Hometask7.Mediator;

public class Main {

    public static void main(String[] args) {

        ChatRoom chat = new ChatRoom();

        User a = new User(chat,"Ali");
        User b = new User(chat,"Dana");
        User c = new User(chat,"Arman");

        chat.add(a);
        chat.add(b);
        chat.add(c);

        a.send("Hello everyone");
    }
}