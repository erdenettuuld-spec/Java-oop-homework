package ShopModel;

public class ThermostatMain {
	public static void main(String[] args) {
        Thermostat t = new Thermostat(21.0);
        System.out.println("Эхлэл: " + t.getTemperature() + "°C, тухтай: " + t.isComfortable());

        t.increase(5);
        System.out.println("increase(5) -> " + t.getTemperature() + "°C");

        t.setTarget(35);
        System.out.println("setTarget(35) -> " + t.getTemperature() + "°C");

        t.decrease();
        System.out.println("decrease() -> " + t.getTemperature() + "°C");
    }
}

