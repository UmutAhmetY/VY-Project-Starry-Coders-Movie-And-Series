
package service;

import model.Icerik;
import model.Film;
import model.Dizi;

public class IzlemePlani {

    private Icerik[] icerikListesi;
    private int elemanSayisi;

    public IzlemePlani() {

        icerikListesi = new Icerik[100];

        elemanSayisi = 0;
    }

    public boolean icerikEkle(Icerik icerik) {

        if (icerik == null) {
            return false;
        }

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getAd().equalsIgnoreCase(icerik.getAd())
                    && icerikListesi[i].getClass() == icerik.getClass()) {

                return false;
            }
        }

        if (elemanSayisi == icerikListesi.length) {
            kapasiteArttir();
        }

        icerikListesi[elemanSayisi] = icerik;

        elemanSayisi++;

        return true;
    }

    public boolean icerikSil(int id) {

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getId() == id) {

                for (int j = i; j < elemanSayisi - 1; j++) {
                    icerikListesi[j] = icerikListesi[j + 1];
                }

                icerikListesi[elemanSayisi - 1] = null;

                elemanSayisi--;

                return true;
            }
        }

        return false;
    }

    public void icerikGuncelle(int id, String yeniDurum) {

        for (int i = 0; i < elemanSayisi; i++) {        // tüm icerik listesini dolaşıyoruz ve aradığımız içerikse izleme durumunu
                                                        // değişiyoruz
            if (icerikListesi[i].getId() == id) {

                icerikListesi[i].setIzlemeDurumu(yeniDurum);

                return;
            }

        }

    }

    public void bolumIlerlemeKaydet(int id, int izlenenBolum) {

        for (int i = 0; i < elemanSayisi; i++) {

            if (icerikListesi[i].getId() == id // burada hem istediğimiz içerik mi ve dizi olup olmadığını kontrol
                                               // ediyoruz.
                    && icerikListesi[i] instanceof Dizi) {

                Dizi dizi = (Dizi) icerikListesi[i];

                if (izlenenBolum >= 0 // burda izlenen bölüm değişkenimizi 0 dan küçük ve toplam bölümden az
                                      // olduğundan emin oluyoruz.
                        && izlenenBolum <= dizi.getToplamBolumSayisi()) {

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
                                                                                         // diziye ekliyoruz.

                bulunanIcerikler[indeks] = icerikListesi[i];
                indeks++;

            }

        }
        return bulunanIcerikler; // Oluşturduğumuz diziyi return ediyoruz.

    }

    
private int karsilastir(Icerik birinci, Icerik ikinci, String kriter) {

    if ("süre".equalsIgnoreCase(kriter)) {
        return Integer.compare(birinci.getSure(), ikinci.getSure());
    }

    if ("ad".equalsIgnoreCase(kriter)) {
        return birinci.getAd().compareToIgnoreCase(ikinci.getAd());
    }

    if ("tamamlanma".equalsIgnoreCase(kriter)) {
        return Double.compare(
            birinci.tamamlanmaOraniHesapla(),
            ikinci.tamamlanmaOraniHesapla()
        );
    }

    throw new IllegalArgumentException("Gecersiz siralama kriteri");
}




    
public void sirala(String kriter) {

    if (kriter == null ||
        (!"ad".equalsIgnoreCase(kriter) &&
         !"sure".equalsIgnoreCase(kriter) &&
         !"tamamlanma".equalsIgnoreCase(kriter))) {

        throw new IllegalArgumentException("Gecersiz siralama kriteri");
    }

    for (int i = 1; i < elemanSayisi; i++) {

        Icerik secilen = icerikListesi[i];

        int j = i - 1;

        while (j >= 0 &&
               karsilastir(icerikListesi[j], secilen, kriter) > 0) {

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
