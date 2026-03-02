package Practice7.Mediator;

public class Main {

    public static void main(String[] args) {

        ChatRoom chat = new ChatRoom();

        User a = new User(chat,"Ali");
        User b = new User(chat,"Dana");

        chat.add(a);
        chat.add(b);

        a.send("Hello");
    }
}