package Practice7.Command;

public class Main {
    public static void main(String[] args) {

        Light l = new Light();
        Remote r = new Remote();

        r.press(new LightOn(l));
        r.undo();
    }
}