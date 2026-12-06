package persistence;

import model.Dizi;
import model.Icerik;

public class DosyaIslemleri {

    private static final String AYIRICI = ";";
    private static final String FILM_ETIKETI = "FILM";
    private static final String DIZI_ETIKETI = "DIZI";
    private static final String KATALOG_SAHIBI = "KATALOG";

    private final String dosyaYolu;

    public DosyaIslemleri(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;
    }

    public String getDosyaYolu() {
        return dosyaYolu;
    }
    
    private String satiraCevir(String sahip, Icerik icerik) {
        String etiket;
        if (icerik instanceof Dizi) {
            etiket = DIZI_ETIKETI;
        } else {
            etiket = FILM_ETIKETI;
        }

        //Dizi ve film ortak
        //String'in içinde ; var olmasını engellliyor alaniTemizle
        String satir = alaniTemizle(sahip) 
                + AYIRICI + etiket
                + AYIRICI + icerik.getId()
                + AYIRICI + alaniTemizle(icerik.getAd())
                + AYIRICI + alaniTemizle(icerik.getTur())
                + AYIRICI + icerik.getSure()
                + AYIRICI + alaniTemizle(icerik.getIzlemeDurumu());

        //Sadece bu üç bilgi dizilerde var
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
    
}