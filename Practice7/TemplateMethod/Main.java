package Practice7.TemplateMethod;

public class Main {
    public static void main(String[] args) {

        Beverage t = new Tea();
        t.make();

        Beverage c = new Coffee();
        c.make();
    }
}