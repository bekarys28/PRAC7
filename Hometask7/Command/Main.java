package Hometask7.Command;

public class Main {

    public static void main(String[] args) {

        Light l = new Light();
        Door d = new Door();
        Thermostat t = new Thermostat();

        Remote r = new Remote();

        r.press(new LightOn(l));
        r.press(new DoorOpen(d));
        r.press(new TempUp(t));

        r.undo();
        r.undo();
    }
}