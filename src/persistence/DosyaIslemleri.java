package persistence;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import model.Dizi;
import model.Icerik;
import model.IcerikTuru;
import model.IzlemeDurumu;
import java.io.BufferedWriter;
import java.io.FileWriter;
import model.Film;

public class DosyaIslemleri {

    private static final String AYIRICI = ";";
    private static final String FILM_ETIKETI = "FILM";
    private static final String DIZI_ETIKETI = "DIZI";
    private static final String KATALOG_SAHIBI = "KATALOG";
    private static final int BASLANGIC_KAPASITESI = 10;
    private static final int FILM_ALAN_SAYISI = 7;
    private static final int DIZI_ALAN_SAYISI = 10;

    private final String dosyaYolu;

    public DosyaIslemleri(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;
    }

    public String getDosyaYolu() {
        return dosyaYolu;
    }

    public boolean kayitYap(String sahip, Icerik[] icerikler) {
        if (sahip == null || sahip.trim().isEmpty()) {
            return false;
        }
        
        if (icerikler == null) {
            return false;
        }

        String[] korunanSatirlar = digerSatirlariOku(sahip);

        if (korunanSatirlar == null) {
            return false;
        }

        //true yazmadık çünkü silinmek istenen satır üstte kalıyor, false yazınca dosyayı baştan tekrar yazıyor
        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaYolu, StandardCharsets.UTF_8, false))) {

            for (int i = 0; i < korunanSatirlar.length; i++) { // korunan satırları yazıyoruz
                yazici.write(korunanSatirlar[i]);
                yazici.newLine();
            }

            for (int i = 0; i < icerikler.length; i++) {
                if (icerikler[i] == null) {
                    continue;
                }
                yazici.write(satiraCevir(sahip, icerikler[i]));
                yazici.newLine();
            }
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Icerik[] okumaYap(String sahip) {
        File dosya = new File(dosyaYolu);
        if (!dosya.exists()) {
            return new Icerik[0];
        }

        String aranacakSahip = alaniTemizle(sahip);
        Icerik[] icerikler = new Icerik[BASLANGIC_KAPASITESI];
        int icerikSayisi = 0;

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya, StandardCharsets.UTF_8))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty()) {
                    continue;
                }

                String satirinSahibi = satir.split(AYIRICI)[0];
                if (!satirinSahibi.equals(aranacakSahip)) {
                    continue;
                }

                Icerik icerik = satirdanIcerikOlustur(satir);
                if (icerik == null) {
                    continue;
                }

                if (icerikSayisi == icerikler.length) {
                    icerikler = icerikDizisiniBuyut(icerikler);
                }
                icerikler[icerikSayisi] = icerik;
                icerikSayisi++;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        Icerik[] sonuc = new Icerik[icerikSayisi];
        for (int i = 0; i < icerikSayisi; i++) {
            sonuc[i] = icerikler[i];
        }
        return sonuc;
    }

    public Icerik[] katalogOku() {
        return okumaYap(KATALOG_SAHIBI);
    }

    public boolean katalogKaydet(Icerik[] icerikler) {
        return kayitYap(KATALOG_SAHIBI, icerikler);
    }

    // Admin katalogdan bir içerik silince o içerik bütün kullanıcıların planlarından da silinir.
    // Katalog satırlarına dokunmaz, onları katalogKaydet yönetiyor.
    public boolean icerigiPlanlardanSil(int id) {
        File dosya = new File(dosyaYolu);
        if (!dosya.exists()) {
            return true;
        }

        String aranacakId = String.valueOf(id);
        String[] kalanSatirlar = new String[BASLANGIC_KAPASITESI];
        int satirSayisi = 0;

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya, StandardCharsets.UTF_8))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty()) {
                    continue;
                }

                String[] parcalar = satir.split(AYIRICI, -1);
                boolean planSatiriMi = !parcalar[0].trim().equals(KATALOG_SAHIBI);
                boolean ayniIdMi = parcalar.length > 2 && parcalar[2].trim().equals(aranacakId);

                if (planSatiriMi && ayniIdMi) {
                    continue; // silinecek satır, kenara koymuyoruz
                }

                if (satirSayisi == kalanSatirlar.length) {
                    kalanSatirlar = satirDizisiniBuyut(kalanSatirlar);
                }
                kalanSatirlar[satirSayisi] = satir;
                satirSayisi++;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaYolu, StandardCharsets.UTF_8, false))) {
            for (int i = 0; i < satirSayisi; i++) {
                yazici.write(kalanSatirlar[i]);
                yazici.newLine();
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private String satiraCevir(String sahip, Icerik icerik) {
        String etiket;
        if (icerik instanceof Dizi) {
            etiket = DIZI_ETIKETI;
        } else {
            etiket = FILM_ETIKETI;
        }

        String turStr = (icerik.getTur() != null) ? icerik.getTur().name() : "";
        String durumStr = (icerik.getIzlemeDurumu() != null) ? icerik.getIzlemeDurumu().name() : "";

        // Dizi ve film ortak
        // String'in içinde ; var olmasını engellliyor alaniTemizle
        String satir = alaniTemizle(sahip)
                + AYIRICI + etiket
                + AYIRICI + icerik.getId()
                + AYIRICI + alaniTemizle(icerik.getAd())
                + AYIRICI + alaniTemizle(turStr)
                + AYIRICI + icerik.getSure()
                + AYIRICI + alaniTemizle(durumStr);

        // Sadece bu üç bilgi dizilerde var
        if (icerik instanceof Dizi) {
            Dizi dizi = (Dizi) icerik;
            satir = satir
                    + AYIRICI + dizi.getBolumBasiSure()
                    + AYIRICI + dizi.getIzlenenBolumSayisi()
                    + AYIRICI + dizi.getToplamBolumSayisi();
        }

        return satir;
    }

    private String alaniTemizle(String metin) {
        if (metin == null) {
            return "";
        }
        return metin.replace(AYIRICI, ",").trim();
    }

    private String[] digerSatirlariOku(String sahip) {
        File dosya = new File(dosyaYolu);
        if (!dosya.exists()) { // Dosya yoksa boş bir dizi döndürür
            return new String[0];
        }

        String aranacakSahip = alaniTemizle(sahip);
        String[] satirlar = new String[BASLANGIC_KAPASITESI];
        int satirSayisi = 0;

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya, StandardCharsets.UTF_8))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty()) {
                    continue;
                }

                String satirinSahibi = satir.split(AYIRICI)[0];
                if (satirinSahibi.equals(aranacakSahip)) {
                    continue; // eğer eşit olursa atlıyoruz çünkü eski satır ve yeni satır çakışmasın diye
                }

                if (satirSayisi == satirlar.length) { // Satır dolunca boyutu arttırıyoruz
                    satirlar = satirDizisiniBuyut(satirlar);
                }
                satirlar[satirSayisi] = satir;
                satirSayisi++;
            }
        } catch (IOException e) { // okuma yarım kalıp hata verirse yanlış bir yazma (eksik) olmasın diye catch
                                  // bloğu var null döndürecek
            e.printStackTrace();
            return null;
        }

        String[] sonuc = new String[satirSayisi]; // elimizdeki dizinin dolu olan kısımları ile yeni bir sonuç dizisi
                                                  // oluşturduk
        for (int i = 0; i < satirSayisi; i++) {
            sonuc[i] = satirlar[i];
        }
        return sonuc;
    }

    private String[] satirDizisiniBuyut(String[] eskiDizi) {
        String[] yeniDizi = new String[eskiDizi.length * 2];
        for (int i = 0; i < eskiDizi.length; i++) {
            yeniDizi[i] = eskiDizi[i];
        }
        return yeniDizi;
    }

    private Icerik satirdanIcerikOlustur(String satir) {
        String[] parcalar = satir.split(AYIRICI, -1);

        try {
            String etiket = parcalar[1].trim();
            int id = Integer.parseInt(parcalar[2].trim());
            String ad = parcalar[3].trim();
            IcerikTuru tur = IcerikTuru.valueOf(parcalar[4].trim());
            int sure = Integer.parseInt(parcalar[5].trim());
            IzlemeDurumu izlemeDurumu = IzlemeDurumu.valueOf(parcalar[6].trim());

            if (etiket.equals(FILM_ETIKETI) && parcalar.length == FILM_ALAN_SAYISI) {
                Film film = new Film(id, sure, ad, tur);
                film.setIzlemeDurumu(izlemeDurumu);
                return film;
            }

            if (etiket.equals(DIZI_ETIKETI) && parcalar.length == DIZI_ALAN_SAYISI) {
                int bolumBasiSure = Integer.parseInt(parcalar[7].trim());
                int izlenenBolumSayisi = Integer.parseInt(parcalar[8].trim());
                int toplamBolumSayisi = Integer.parseInt(parcalar[9].trim());
                return new Dizi(id, sure, ad, tur, izlemeDurumu, bolumBasiSure, izlenenBolumSayisi, toplamBolumSayisi);
            }

        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Bozuk satır atlandı: " + satir);
        }

        return null;
    }

    private Icerik[] icerikDizisiniBuyut(Icerik[] eskiDizi) {
        Icerik[] yeniDizi = new Icerik[eskiDizi.length * 2];
        for (int i = 0; i < eskiDizi.length; i++) {
            yeniDizi[i] = eskiDizi[i];
        }
        return yeniDizi;
    }
}