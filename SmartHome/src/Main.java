public class Main {

    public static void main(String[] args) {

        SmartHome home = new SmartHome();

        SmartLight light = new SmartLight(
                "Лампа", RoomType.BEDROOM);

        SmartThermostat thermostat = new SmartThermostat(
                "Термостат", RoomType.HALLWAY);

        SmartTV tv = new SmartTV(
                "Телевизор", RoomType.LIVING_ROOM);

        home.addDevice(light);
        home.addDevice(thermostat);
        home.addDevice(tv);

        System.out.println("Начальное состояние:");
        home.showDevices();

        home.turnAllOn();

        System.out.println("\nПосле включения:");
        home.showDevices();

        home.increaseValue(0);
        home.increaseValue(1);
        home.decreaseValue(2);

        System.out.println("\nПараметры устройств:");
        System.out.println("Яркость: " + light.getBrightness());
        System.out.println("Температура: " + thermostat.getTemperature());
        System.out.println("Громкость: " + tv.getVolume());

        tv.turnOff();

        System.out.println("\nСостояние после выключения телевизора:");
        home.showDevices();

        System.out.println("\nСтатистика умного дома:");
        home.getStats().showStats();

        home.turnAllOff();

        System.out.println("\nПосле выключения:");
        home.showDevices();
    }
}
