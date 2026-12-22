# Smart Home Automation (Java OOP)

Nesne Yönelimli Programlama (OOP) prensipleri kullanılarak Java ile geliştirilmiş modüler bir akıllı ev ve cihaz yönetim sistemi.

## Özellikler ve Kullanılan OOP Prensipleri

* **Encapsulation:** Cihaz kimlik bilgileri (`deviceId`) ve parametreler (parlaklık, sıcaklık) `private` olarak saklanır, kontrollü getter/setter metotlarıyla yönetilir.
* **Abstraction:** `SmartDevice` soyut sınıfı ortak yapıyı ve zorunlu `operate()` metodunu tanımlar.
* **Inheritance:** `SmartLight` ve `SmartThermostat` sınıfları `SmartDevice` üst sınıfından türer.
* **Interface:** `Controllable` ve `Reportable` arayüzleriyle çoklu arayüz uygulama yapısı kurulmuştur.
* **Polymorphism:** Tüm cihazlar `SmartHomeHub` içinde tek bir `List<SmartDevice>` koleksiyonunda tutulur ve `operate()` / `generateReport()` çağrıları cihaz türüne göre dinamik çalışır.

## Proje Yapısı

* `Controllable.java` – Açma/kapama kontrol arayüzü
* `Reportable.java` – Durum raporlama arayüzü
* `SmartDevice.java` – Soyut üst sınıf
* `SmartLight.java` – Akıllı lamba sınıfı
* `SmartThermostat.java` – Akıllı termostat sınıfı
* `SmartHomeHub.java` – Merkezi yönetim sınıfı
* `Main.java` – Senaryo test sınıfı

## Çalıştırma

```bash
javac *.java
java Main