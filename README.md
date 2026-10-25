# VY-Project---Starry-Coders
Bu depo, 2026-2027 güz dönemi Veri Yapıları dersinin projesini içerir.

# Film ve Dizi Takip Uygulaması

Bu proje, kullanıcıların izledikleri ve izleyecekleri film ile dizileri takip etmelerini, durumlarını güncellemelerini, kişisel izleme planları oluşturmalarını ve admin/kullanıcı rolleri üzerinden içerik yönetimini sağlayan Java tabanlı bir masaüstü uygulamasıdır.


## Ekip Üyeleri ve Görev Dağılımı

* **Umut Ahmet Yıldırım:** View / UI Katmanı (SceneBuilder kullanılarak kullanıcı arayüzlerinin tasarlanması, `NormalKullanici` ve `Admin` panellerinin oluşturulması, butonların ve ekran bileşenlerinin arka plan kodlarına bağlanıp görev atamalarının yapılması).
* **Mahmut Tümo:** Core / Model Katmanı (`Icerik`, `Film`, `Dizi` hiyerarşisinin kodlanması; kalıtım, polimorfizm ve kapsülleme/encapsulation yapılarının kurulması).
* **Hasan Adar Yakut:** Service & Util Katmanı (`IzlemePlani` sınıfındaki dinamik dizi yapısının oluşturulması, dizi üzeri arama/sıralama algoritmalarının yazılması ve `DosyaIslemleri` ile `.txt` formatında veri saklama/okuma mantığının geliştirilmesi).
* **İremsu İlter:** Kullanıcı Katmanı (`Kullanici` soyut üst sınıfı ile `NormalKullanici` ve `Admin` alt sınıflarının kodlanması, kullanıcı hiyerarşisi ve oturum yetkilendirmesinin kurulması).


## Kullanılan Teknolojiler

* **Dil:** Java (JDK 17+)
* **Arayüz (UI):** JavaFX / SceneBuilder
* **Versiyon Kontrolü:** Git & GitHub


## Klasör Yapısı

.
├── docs/                      # UML diyagramları ve dokümantasyon
│   └── Nihai_Diyagram.png
├── src/                       # Kaynak kodlar
│   ├── model/                 # Icerik, Film, Dizi, Kullanici, Admin, NormalKullanici
│   ├── service/               # IzlemePlani (Veri Yapısı ve İş Mantığı)
│   ├── util/                  # DosyaIslemleri
│   └── view/                  # AnaEkran ve UI Controller bileşenleri
|       ├── Dizi.java
|       ├── Film.java
|       ├── Icerik.java
|       └── Main.java
├── .gitignore
└── README.md
