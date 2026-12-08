import java.util.ArrayList;

public class SmartHome {

    private ArrayList<SmartDevice> devices = new ArrayList<>();

    public void addDevice(SmartDevice device) {
        devices.add(device);
    }

    public void turnAllOn() {
        for (SmartDevice device : devices) {
            device.turnOn();
        }
    }

    public void turnAllOff() {
        for (SmartDevice device : devices) {
            device.turnOff();
        }
    }

    public void increaseValue(int index) {
        if (index >= 0 && index < devices.size()) {
            if (devices.get(index) instanceof Controllable controllable) {
                controllable.increaseValue();
            }
        }
    }

    public void decreaseValue(int index) {
        if (index >= 0 && index < devices.size()) {
            if (devices.get(index) instanceof Controllable controllable) {
                controllable.decreaseValue();
            }
        }
    }

    public void showDevices() {
        for (SmartDevice device : devices) {
            System.out.println(
                    device.getName() + " | " +
                            device.getRoom() + " | " +
                            (device.isOn() ? "Включено" : "Выключено") ///  используем тернарный оператор, чтобы упростить if else
            );
        }
    }

    public HomeStats getStats() {
        int active = 0;

        for (SmartDevice device : devices) {
            if (device.isOn()) {
                active++;
            }
        }

        return new HomeStats(devices.size(), active);
    }

    public static class HomeStats {

        private final int totalDevices;
        private final int activeDevices;

        public HomeStats(int totalDevices, int activeDevices) {
            this.totalDevices = totalDevices;
            this.activeDevices = activeDevices;
        }

        public void showStats() {
            System.out.println("Всего устройств: " + totalDevices);
            System.out.println("Включено: " + activeDevices);
            System.out.println("Выключено: " + (totalDevices - activeDevices));
        }
    }
}
