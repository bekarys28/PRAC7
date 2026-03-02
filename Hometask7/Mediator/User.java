package Hometask7.Mediator;

public class User {

    String name;
    ChatRoom chat;

    public User(ChatRoom c,String n){
        chat=c;
        name=n;
    }

    void send(String msg){
        chat.send(name+": "+msg,this);
    }

    void receive(String msg){
        System.out.println(msg);
    }
}