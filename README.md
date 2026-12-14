# Starry Coders — Film ve Dizi İzleme Takip Uygulaması

İnönü Üniversitesi Bilgisayar Mühendisliği **Veri Yapıları (Data Structures)** dersi kapsamında geliştirilen; dış kütüphane kullanılmadan sıfırdan tasarlanmış özel veri yapıları, arama/sıralama algoritmaları ve modern **JavaFX** arayüzüne sahip masaüstü içerik yönetim sistemidir.

---

## 🚀 Öne Çıkan Özellikler

* **Özel Veri Yapıları ve Algoritmalar:** Hazır koleksiyon yapıları (`ArrayList` vb.) yerine özel olarak kodlanmış dinamik diziler, arama ve sıralama algoritmaları ile yüksek performanslı veri yönetimi.
* **Rol Tabanlı Yetkilendirme:**
  * **Normal Kullanıcı:** Katalogdaki film ve dizileri görüntüleme, izleme listesine ekleme, izlenen bölüm sayısını artırma, tamamlanma yüzdesi takibi ve tür bazlı istatistikleri görüntüleme.
  * **Admin:** Ortak kataloğa yeni film/dizi ekleme, içerik güncelleme, silme ve kullanıcı/katalog verilerini yönetme.
* **Kalıcı Dosya Depolama (Persistence):** Tüm kullanıcı hesapları, kişisel izleme listeleri ve ana katalog verileri `.txt` tabanlı özel ayrıştırıcı (parser) formatıyla kalıcı olarak saklanır.
* **Kapsamlı Veri Doğrulama (Validation):**
  * Ad/Soyad ve kullanıcı adı alanları için Regex tabanlı karakter ve uzunluk kontrolleri.
  * Dizi içeriklerinde toplam sürenin `(bölüm başı süre × toplam bölüm sayısı) ± %10` tolerans aralığında tutulmasını sağlayan akıllı kısıtlama ve hata yönetimi.
* **İnteraktif JavaFX Arayüzü:** Dinamik ilerleme çubukları (progress bar), tür dağılım grafikleri ve anlık kullanıcı geri bildirimleri.

---

## Mimari ve Proje Yapısı

Proje, Nesne Yönelimli Programlama (OOP) prensiplerine uygun olarak katmanlı mimaride tasarlanmıştır:

```text
VY-Project-Starry-Coders/
├── docs/                           # Proje diyagramları ve tasarım dokümanları
│   ├── UML Diyagram.png          # Sistemin UML sınıf diyagramı
│   └── useCaseTaslak.png           # Kullanım senaryosu (Use-Case) taslağı
├── src/
│   ├── model/                      # Veri modelleri, kalıtım, enum'lar ve iş kuralları
│   │   ├── Admin.java              # Katalog yönetim yetkilerine sahip yönetici sınıfı
│   │   ├── Dizi.java               # Bölüm takibi ve ±%5 süre kısıtlaması içeren dizi modeli
│   │   ├── Film.java               # Icerik sınıfından türeyen film modeli
│   │   ├── Icerik.java             # Soyut/üst içerik sınıfı (ortak özellikler ve doğrulamalar)
│   │   ├── IcerikTuru.java         # İçerik türlerini tanımlayan Enum (AKSIYON, DRAM vb.)
│   │   ├── IzlemeDurumu.java       # İzleme durumlarını tanımlayan Enum (IZLENMEDI vb.)
│   │   ├── Kullanici.java          # Soyut kullanıcı üst sınıfı
│   │   └── NormalKullanici.java    # Standart izleyici yetkileri ve kişisel liste yönetimi
│   ├── persistence/                # Kalıcı dosya okuma ve yazma işlemleri
│   │   ├── DosyaIslemleri.java     # Katalog verilerinin (.txt) okunması ve kaydedilmesi
│   │   └── KullaniciDosyaIslemleri.java # Kullanıcı hesapları ve izleme listelerinin dosya yönetimi
│   ├── service/                    # İş mantığı, filtreleme ve planlama servisleri
│   │   ├── IcerikFiltre.java       # Tür, durum ve arama kriterlerine göreltreleme mantığı
│   │   └── IzlemePlani.java        # Kişisel izleme listesi yönetimi ve istatistik hesaplamaları fi
│   └── view/                       # JavaFX FXML arayüz tasarımları, CSS stilleri ve Controller sınıfları
|       ├── images/                 # Görsellerin bulunduğu klasör
|       ├── sounds/                 # Ses dosyalarının bulunduğu klasör
|       ├── AppStarter.java         # UygulamayiBaslat.java dosyasının yardımcı başlatıcı dosyası
|       ├── GirisController.java    # Giriş sayfasının FXML dosyasının controller dosyası
|       ├── GirisEkrani.fxml        # Giriş sayfasının frontend kodu
|       ├── KullaniciController.java # Uygulama ana sayfasının FXML dosyasının controller dosyası
|       ├── KullaniciPaneli.fxml    # Uygulamanın ana penceresinin frontend kodu
|       └── UygulamayiBaslat.java   # Uygulamayı başlatan dosya
├── icerikler.txt                   # Varsayılan film ve dizi kataloğu (6 Tür, 26 İçerik)
├── kullanicilar.txt                # Kayıtlı kullanıcı hesapları ve kişisel izleme verileri
└── README.md