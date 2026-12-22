public class SmartLight extends SmartDevice {
    private int brightness; // 0 - 100 arası

    public SmartLight(String deviceId, String name, int brightness) {
        super(deviceId, name);
        setBrightness(brightness);
    }

    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int brightness) {
        if (brightness < 0) {
            this.brightness = 0;
        } else if (brightness > 100) {
            this.brightness = 100;
        } else {
            this.brightness = brightness;
        }
    }

    @Override
    public void operate() {
        if (isOn) {
            System.out.println(getName() + " çalışıyor: %" + brightness + " parlaklıkta aydınlatma sağlanıyor.");
        } else {
            System.out.println(getName() + " kapalı olduğu için ışık vermiyor.");
        }
    }

    @Override
    public String generateReport() {
        return String.format("[Lamba] ID: %s | Ad: %s | Durum: %s | Parlaklık: %%%d",
                getDeviceId(), getName(), isOn ? "Açık" : "Kapalı", brightness);
    }
}