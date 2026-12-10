package service;

import model.Icerik;
import model.Kullanici;
import model.Film;
import model.Dizi;
import model.IzlemeDurumu;

public class IzlemePlani {

    private Icerik[] icerikListesi;
    private int elemanSayisi;
    private Kullanici kullanici;

    public IzlemePlani() {

        icerikListesi = new Icerik[10];

        elemanSayisi = 0;
    }

    public Kullanici getKullanici() {
        return kullanici;
    }

    public Icerik[] getIcerikListesi() {
        return icerikListesi;
    }

    public boolean setIcerikListesi(Icerik[] icerikListesi) {
        if (icerikListesi == null)
            return false;

        this.icerikListesi = icerikListesi;
        int sayac = 0;
        for (Icerik icerik : icerikListesi) {
            if (icerik != null)
                sayac++;
        }
        this.elemanSayisi = sayac;
        return true;
    }

    public boolean setKullanici(Kullanici kullanici) {
        if (kullanici == null)
            return false;
        this.kullanici = kullanici;
        return true;
    }

    public boolean icerikEkle(Icerik icerik) {

        if (icerik == null) {
            return false; // içerik null ise ekleme yapmamamk için false döndürüyoruz.
        }

        for (int i = 0; i < elemanSayisi; i++) {

            //aynı içerik varsa eklememek için false döndürüyoruz
            if (icerikListesi[i].getAd().equalsIgnoreCase(icerik.getAd())
                    && icerikListesi[i].getClass() == icerik.getClass()) {

                return false;
            }
        }

        if (elemanSayisi == icerikListesi.length) { // kapasite dolarsa kapasite arttır metodumuzu çağırıyoruz.
            kapasiteArttir();
        }

        icerikListesi[elemanSayisi] = icerik; // yeni içeriği en son kaldığımız indexe ekliyoruz.

        elemanSayisi++;

        return true;
    }

    public boolean icerikSil(int id) {

        for (int i = 0; i < elemanSayisi; i++) { // i ile sileceğimiz içeriği arıyoruz

            if (icerikListesi[i].getId() == id) { // bulduktan sonra j ile kaydırma yapmak için yeni bir döngü
                                                  // başlatıyoruz.

                for (int j = i; j < elemanSayisi - 1; j++) { // elemanlarımızı kaydırarak istediğimiz inxdeki elemani
                                                             // siliyoruz.
                    icerikListesi[j] = icerikListesi[j + 1];
                }

                icerikListesi[elemanSayisi - 1] = null; // son iki eleman aynı olduğu için sonuncusunu null yapıyoruz.

                elemanSayisi--; // 1 eleman sildiğimiz için eleman sayımızı bir azaltıyoruz.

                return true;
            }
        }

        return false;
    }

    public void icerikGuncelle(int id, IzlemeDurumu yeniDurum) {

        for (int i = 0; i < elemanSayisi; i++) { // tüm icerik listesini dolaşıyoruz ve aradığımız içerikse izleme
                                                 // durumunu
                                                 // değişiyoruz
            if (icerikListesi[i].getId() == id) {

                icerikListesi[i].setIzlemeDurumu(yeniDurum);

                return;
            }

        }

    }

    public void bolumIlerlemeKaydet(int id, int izlenenBolum) {

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getId() == id && icerikListesi[i] instanceof Dizi) { // burada hem istediğimiz içerik
                                                                                      // mi ve dizi olup olmadığını
                                                                                      // kontrol
                                                                                      // ediyoruz.

                Dizi dizi = (Dizi) icerikListesi[i]; // dizi nesnesine erişebilmek için yeni bir referans oluşturyoruz.

                if (izlenenBolum >= 0 && izlenenBolum <= dizi.getToplamBolumSayisi()) { // burda izlenen bölüm
                                                                                        // değişkenimizi 0 dan küçük ve
                                                                                        // toplam bölümden az
                                                                                        // olduğundan emin oluyoruz.

                    dizi.setIzlenenBolumSayisi(izlenenBolum); // izlenen bölümü güncelliyoruz.

                    return;
                }

                return;
            }
        }
    }

    public Icerik[] sorgula(String kelime) {

        if (kelime == null) {
            return new Icerik[0]; // kelime yazılmazsa boş dizi döndür.
        }
        int bulunanElemanSayisi = 0; // sayaç ekliyoruz

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getAd().toLowerCase().contains(kelime.toLowerCase())) { // eğer isim eşleşiyorsa sayaç
                                                                                         // arttırıyoruz.
                bulunanElemanSayisi++;
            }
        }
        Icerik[] bulunanIcerikler = new Icerik[bulunanElemanSayisi]; // bulunan eleman sayısı kadar yeni bir dizi
                                                                     // oluşturuyoruz.

        int indeks = 0;

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getAd().toLowerCase().contains(kelime.toLowerCase())) { // eşleşen içerikleri yeni
                                                                                         // diziye kopyalıyoruz.

                bulunanIcerikler[indeks] = icerikListesi[i];
                indeks++;

            }

        }
        return bulunanIcerikler; // Oluşturduğumuz diziyi return ediyoruz.

    }

    private int karsilastir(Icerik birinci, Icerik ikinci, String kriter) {

        if ("süre".equalsIgnoreCase(kriter)) {
            return Integer.compare(birinci.getSure(), ikinci.getSure()); // süreye göre değer döndürüyoruz.
        }

        if ("ad".equalsIgnoreCase(kriter)) {
            return birinci.getAd().compareToIgnoreCase(ikinci.getAd());
        }

        if ("tamamlanma".equalsIgnoreCase(kriter)) {
            return Double.compare(
                    birinci.tamamlanmaOraniHesapla(),
                    ikinci.tamamlanmaOraniHesapla());
        }

        throw new IllegalArgumentException("Gecersiz siralama kriteri");
    }

    public void sirala(String kriter) {

        if (kriter == null || (!"ad".equalsIgnoreCase(kriter) && !"sure".equalsIgnoreCase(kriter)
                && !"tamamlanma".equalsIgnoreCase(kriter))) {

            throw new IllegalArgumentException("Gecersiz siralama kriteri");
        }

        for (int i = 1; i < elemanSayisi; i++) {

            Icerik secilen = icerikListesi[i];

            int j = i - 1;

            while (j >= 0 && karsilastir(icerikListesi[j], secilen, kriter) > 0) {

                icerikListesi[j + 1] = icerikListesi[j];

                j--;
            }

            icerikListesi[j + 1] = secilen;
        }
    }

    public void planiListele() {

        if (elemanSayisi == 0) {
            System.out.println("Izleme plani bos.");
            return;
        }

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i] instanceof Film) {
                System.out.println("Icerik tipi: Film");
            } else if (icerikListesi[i] instanceof Dizi) {
                System.out.println("Icerik tipi: Dizi");
            }

            System.out.println("Ad: " + icerikListesi[i].getAd());
            System.out.println("Tur: " + icerikListesi[i].getTur());
            System.out.println("Sure: " + icerikListesi[i].getSure());
            System.out.println("Izleme Durumu: " + icerikListesi[i].getIzlemeDurumu());

            System.out.println("-------------------");
        }
    }

    private void kapasiteArttir() {

        Icerik[] yeniDizi = new Icerik[icerikListesi.length * 2];

        for (int i = 0; i < elemanSayisi; i++) {
            yeniDizi[i] = icerikListesi[i];
        }

        icerikListesi = yeniDizi;
    }

    public Icerik[] getAktifIcerikler() {

        Icerik[] aktifIcerikler = new Icerik[elemanSayisi];

        for (int i = 0; i < elemanSayisi; i++) {
            aktifIcerikler[i] = icerikListesi[i];
        }

        return aktifIcerikler;
    }
}