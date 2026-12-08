public class SmartLight extends SmartDevice implements Controllable {

    private int brightness;

    public SmartLight(String name, RoomType room) {
        super(name, room);
        this.brightness = 50;
    }

    @Override
    public void increaseValue() {
        brightness = Math.min(100, brightness + 10);
    }

    @Override
    public void decreaseValue() {
        brightness = Math.max(0, brightness - 10);
    }

    public int getBrightness() {
        return brightness;
    }
}
