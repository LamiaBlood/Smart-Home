public class SmartThermostat extends SmartDevice implements Controllable {

    private int temperature;

    public SmartThermostat(String name, RoomType room) {
        super(name, room);
        this.temperature = 22;
    }

    @Override
    public void increaseValue() {
        temperature = Math.min(30, temperature + 1);
    }

    @Override
    public void decreaseValue() {
        temperature = Math.max(16, temperature - 1);
    }

    public int getTemperature() {
        return temperature;
    }
}
