import java.util.ArrayList;
import java.util.List;

public class SmartHomeHub {
    private final List<SmartDevice> devices;

    public SmartHomeHub() {
        this.devices = new ArrayList<>();
    }

    public void addDevice(SmartDevice device) {
        if (device != null) {
            devices.add(device);
            System.out.println(device.getName() + " sisteme eklendi.");
        }
    }

    public void turnAllOn() {
        System.out.println("\n--- Tüm Cihazlar Açılıyor ---");
        for (SmartDevice device : devices) {
            device.turnOn();
        }
    }

    public void turnAllOff() {
        System.out.println("\n--- Tüm Cihazlar Kapatılıyor ---");
        for (SmartDevice device : devices) {
            device.turnOff();
        }
    }

    public void runAllOperations() {
        System.out.println("\n--- Cihaz Çalışma Rutinleri (Polymorphism) ---");
        for (SmartDevice device : devices) {
            device.operate();
        }
    }

    public void printAllReports() {
        System.out.println("\n--- Sistem Durum Raporu ---");
        for (SmartDevice device : devices) {
            System.out.println(device.generateReport());
        }
    }
}
