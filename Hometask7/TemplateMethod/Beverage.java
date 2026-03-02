package Hometask7.TemplateMethod;

abstract class Beverage {

    final void prepare() {
        boil();
        brew();
        pour();
        if (want())
            add();
    }

    void boil() {
        System.out.println("Boil");
    }

    abstract void brew();
    abstract void add();

    void pour() {
        System.out.println("Pour");
    }

    boolean want() {
        return true;
    }
}