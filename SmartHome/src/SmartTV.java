public class SmartTV extends SmartDevice implements Controllable {

    private int volume;

    public SmartTV(String name, RoomType room) {
        super(name, room);
        this.volume = 20;
    }

    @Override
    public void increaseValue() {
        volume = Math.min(100, volume + 5);
    }

    @Override
    public void decreaseValue() {
        volume = Math.max(0, volume - 5);
    }

    public int getVolume() {
        return volume;
    }
}
