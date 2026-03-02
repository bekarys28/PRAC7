package Practice7.TemplateMethod;

public class Coffee extends Beverage {

    void brew() {
        System.out.println("Coffee brewing");
    }

    void add() {
        System.out.println("Add sugar");
    }
}