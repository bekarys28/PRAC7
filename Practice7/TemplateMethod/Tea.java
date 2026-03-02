package Practice7.TemplateMethod;

public class Tea extends Beverage {

    void brew() {
        System.out.println("Tea brewing");
    }

    void add() {
        System.out.println("Add lemon");
    }
}