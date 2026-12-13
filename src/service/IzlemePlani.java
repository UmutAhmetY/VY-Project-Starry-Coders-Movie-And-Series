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

    
public boolean setIcerikListesi(Icerik[] yeniIcerikler) {

    if (yeniIcerikler == null) {
        return false;}                               /*  Gelen dizinin null olup olmadığını kontrol ediyoruz.
                                                     Kapasitesi en az 10 olan yeni bir dizi oluşturuyoruz.
                                                    Gelen dizideki boş olmayan içerikleri yeni dizinin başından itibaren yerleştiriyoruz.
                                                     this.icerikListesi = yeniDizi; ile izleme planımızın kullandığı diziyi değiştiriyoruz.
                                                     this.elemanSayisi = sayac; ile aktif içerik sayısını güncelliyoruz.
                                                     return true; ile işlemin başarılı olduğunu bildiriyoruz.                    */

    Icerik[] yeniDizi =
            new Icerik[Math.max(10, yeniIcerikler.length)];

    int sayac = 0;

    for (Icerik icerik : yeniIcerikler) {

        if (icerik != null) {
            yeniDizi[sayac] = icerik;
            sayac++;
        }
    }

    this.icerikListesi = yeniDizi;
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

            // aynı içerik varsa eklememek için false döndürüyoruz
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

        // tüm icerik listesini dolaşıyoruz ve aradığımız içerikse izleme durumunu
        // değiştiriyoruz
        for (int i = 0; i < elemanSayisi; i++) {
            if (icerikListesi[i].getId() == id) {

                icerikListesi[i].setIzlemeDurumu(yeniDurum);

                return;
            }

        }

    }

    public void bolumIlerlemeKaydet(int id, int izlenenBolum) {

        for (int i = 0; i < elemanSayisi; i++) {

            // burada hem istediğimiz içerik mi ve dizi olup olmadığını kontrol ediyoruz
            if (icerikListesi[i].getId() == id && icerikListesi[i] instanceof Dizi) {

                Dizi dizi = (Dizi) icerikListesi[i]; // dizi nesnesine erişebilmek için yeni bir referans oluşturyoruz.

                // burda izlenen bölüm değişkenimizi 0 dan küçük ve toplam bölümden az
                // olduğundan emin oluyoruz.
                if (izlenenBolum >= 0 && izlenenBolum <= dizi.getToplamBolumSayisi()) {

                    dizi.setIzlenenBolumSayisi(izlenenBolum); // izlenen bölümü güncelliyoruz.

                    return;
                }

                return;
            }
        }
    }

    public Icerik[] sorgula(String kelime) { // Doğrusal Arama yapıyor

        if (kelime == null) {
            return new Icerik[0]; // kelime yazılmazsa boş dizi döndür.
        }
        int bulunanElemanSayisi = 0; // sayaç ekliyoruz

        for (int i = 0; i < elemanSayisi; i++) {

            // eğer isim eşleşiyorsa sayaç artırıyoruz
            if (icerikListesi[i].getAd().toLowerCase().contains(kelime.toLowerCase())) {
                bulunanElemanSayisi++;
            }
        }
        // bulunan eleman sayısı kadar yeni bir dizi oluşturuyoruz
        Icerik[] bulunanIcerikler = new Icerik[bulunanElemanSayisi];

        int indeks = 0;

        for (int i = 0; i < elemanSayisi; i++) {

            // eşleşen içerikleri yeni diziye kopyalıyoruz
            if (icerikListesi[i].getAd().toLowerCase().contains(kelime.toLowerCase())) {

                bulunanIcerikler[indeks] = icerikListesi[i];
                indeks++;

            }

        }
        return bulunanIcerikler; // Oluşturduğumuz diziyi return ediyoruz.

    }

    private int karsilastir(Icerik birinci, Icerik ikinci, String kriter) {

        if ("sure".equalsIgnoreCase(kriter)) {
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

    public Icerik[] sirala(String kriter) {
        if (kriter == null || (!"ad".equalsIgnoreCase(kriter) && !"sure".equalsIgnoreCase(kriter)
                && !"tamamlanma".equalsIgnoreCase(kriter))) {
            throw new IllegalArgumentException("Geçersiz sıralama kriteri");
        }

        // null elemanlardan kurtulmak için yeni dizi açtık
        Icerik[] sonuc = new Icerik[elemanSayisi];
        int sayac = 0;
        for (int i = 0; i < icerikListesi.length; i++) {
            if (icerikListesi[i] != null && sayac < elemanSayisi) {
                sonuc[sayac++] = icerikListesi[i];
            }
        }

        // yeni diziyi sıralıyoruz
        for (int i = 1; i < sayac; i++) {
            Icerik secilen = sonuc[i];
            int j = i - 1;

            while (j >= 0 && karsilastir(sonuc[j], secilen, kriter) > 0) {
                sonuc[j + 1] = sonuc[j];
                j--;
            }

            sonuc[j + 1] = secilen;
        }

        return sonuc;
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

        int yeniKapasite = Math.max(10, icerikListesi.length * 2);

        Icerik[] yeniDizi = new Icerik[yeniKapasite];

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