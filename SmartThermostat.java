public class SmartThermostat extends SmartDevice {
    private double targetTemperature; // Santigrat derece

    public SmartThermostat(String deviceId, String name, double targetTemperature) {
        super(deviceId, name);
        setTargetTemperature(targetTemperature);
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(double targetTemperature) {
        if (targetTemperature >= 10.0 && targetTemperature <= 35.0) {
            this.targetTemperature = targetTemperature;
        } else {
            System.out.println("Uyarı: Sıcaklık 10°C ile 35°C arasında olmalıdır. Varsayılan olarak 22°C ayarlandı.");
            this.targetTemperature = 22.0;
        }
    }

    @Override
    public void operate() {
        if (isOn) {
            System.out.println(getName() + " çalışıyor: Ortam sıcaklığı " + targetTemperature + "°C seviyesine dengeleniyor.");
        } else {
            System.out.println(getName() + " kapalı olduğu için iklimlendirme yapılmıyor.");
        }
    }

    @Override
    public String generateReport() {
        return String.format("[Termostat] ID: %s | Ad: %s | Durum: %s | Hedef Sıcaklık: %.1f°C",
                getDeviceId(), getName(), isOn ? "Açık" : "Kapalı", targetTemperature);
    }
}