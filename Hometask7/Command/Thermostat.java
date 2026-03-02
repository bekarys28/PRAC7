package Hometask7.Command;

public class Thermostat {

    int temp = 20;

    public void up() {
        temp++;
        System.out.println("Temp: " + temp);
    }

    public void down() {
        temp--;
        System.out.println("Temp: " + temp);
    }
}