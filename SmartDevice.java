public abstract class SmartDevice implements Controllable, Reportable {
    // Encapsulation: Hassas ve benzersiz veriler private
    private final String deviceId;
    private String name;
    // Alt sınıfların doğrudan erişebilmesi için protected
    protected boolean isOn;

    public SmartDevice(String deviceId, String name) {
        this.deviceId = deviceId;
        this.name = name;
        this.isOn = false;
    }

    // Getter ve Setter metotları
    public String getDeviceId() {
        return deviceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public boolean isOn() {
        return isOn;
    }

    // Ortak gövdeli arayüz metotları
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " açıldı.");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(name + " kapatıldı.");
    }

    // Alt sınıfların kendilerine özgü doldurması zorunlu metot
    public abstract void operate();
}