package SmartHome;

public class SmartLight extends SmartDevice implements Switchable {

    SmartLight(String name) {
        super(name);
    }

    public void turnOn() {
        System.out.println("Light is ON");
    }

    public void turnOff() {
        System.out.println("Light is OFF");
    }

    void operate() {
        System.out.println("Controlling smart light");
    }
}