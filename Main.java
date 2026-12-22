public class Main {
    public static void main(String[] args) {
        // 1. Boş akıllı ev yönetim merkezi oluşturulur
        SmartHomeHub hub = new SmartHomeHub();

        // 2. Farklı cihaz türlerinden nesneler oluşturulur ve başlangıç değerleri atanır
        SmartLight livingRoomLight = new SmartLight("LGT-01", "Salon Lambası", 60);
        SmartLight bedroomLight = new SmartLight("LGT-02", "Yatak Odası Lambası", 30);
        SmartThermostat mainThermostat = new SmartThermostat("THM-01", "Merkezi Termostat", 21.5);

        // 3. Cihazlar merkeze kaydedilir ve toplu açılış komutu gönderilir
        System.out.println("--- Cihaz Kayıtları ---");
        hub.addDevice(livingRoomLight);
        hub.addDevice(bedroomLight);
        hub.addDevice(mainThermostat);
        hub.turnAllOn();

        // 4. Cihazlara özel metotlarla parametreler güncellenir
        System.out.println("\n--- Parametre Güncellemeleri ---");
        livingRoomLight.setBrightness(85);
        mainThermostat.setTargetTemperature(23.0);
        System.out.println("Salon Lambası parlaklığı %85, Merkezi Termostat sıcaklığı 23.0°C olarak güncellendi.");

        // 5. Polymorphism ile her cihaz kendi çalışma rutinini (operate) yürütür
        hub.runAllOperations();

        // 6. Tüm cihazların anlık durum raporları konsola yazdırılır
        hub.printAllReports();
    }
}