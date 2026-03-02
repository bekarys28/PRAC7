package Practice7.Mediator;

public class User {

    private Mediator med;
    private String name;

    public User(Mediator m, String n) {
        med = m;
        name = n;
    }

    public void send(String msg) {
        med.send(name + ": " + msg, this);
    }

    public void receive(String msg) {
        System.out.println(msg);
    }
}