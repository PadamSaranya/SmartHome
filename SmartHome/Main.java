package SmartHome;
public class Main {

    public static void main(String[] args) {

        SmartDevice d1 = new SmartLight("Living Room Light");

        SmartDevice d2 = new SmartFan("Bedroom Fan");

        SmartDevice d3 = new SmartAC("Hall AC");

        SmartDevice[] devices = {d1, d2, d3};

        for (SmartDevice d : devices) {

            System.out.println(d.getDeviceName());

            d.operate();

            System.out.println("----------------");
        }

        SmartFan fan = (SmartFan) d2;

        fan.turnOn();
        fan.adjust();
        fan.turnOff();
    }
}