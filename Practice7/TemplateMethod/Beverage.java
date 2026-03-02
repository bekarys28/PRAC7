package Practice7.TemplateMethod;

abstract class Beverage {

    public final void make() {
        boil();
        brew();
        pour();
        add();
    }

    void boil() {
        System.out.println("Boil water");
    }

    abstract void brew();

    void pour() {
        System.out.println("Pour");
    }

    abstract void add();
}