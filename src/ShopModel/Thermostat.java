package ShopModel;
public class Thermostat {
    public static final double MIN_TEMP = 10.0;
    public static final double MAX_TEMP = 30.0;
    public static final double DEFAULT_STEP = 0.5;

    private double temperature;

    public Thermostat() {
        this.temperature = 21.0;
    }

    public Thermostat(double temperature) {
        setTarget(temperature);
    }

    private double clamp(double temp) {
        if (temp < MIN_TEMP) {
            return MIN_TEMP;
        }
        if (temp > MAX_TEMP) {
            return MAX_TEMP;
        }
        return temp;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTarget(double target) {
        this.temperature = clamp(target);
    }

    public void increase() {
        increase(DEFAULT_STEP);
    }

    public void increase(double step) {
        if (step < 0) {
            System.out.println("Буруу алхам");
            return;
        }
        this.temperature = clamp(this.temperature + step);
    }

    public void decrease() {
        decrease(DEFAULT_STEP);
    }

    public void decrease(double step) {
        if (step < 0) {
            System.out.println("Буруу алхам");
            return;
        }
        this.temperature = clamp(this.temperature - step);
    }

    public boolean isComfortable() {
        return temperature >= 20.0 && temperature <= 24.0;
    }
}

