package service;

import model.Dizi;
import model.Icerik;
import model.IcerikTuru;
import model.IzlemeDurumu;
import java.util.Locale;

public class IcerikFiltre {

    public enum IcerikTipi {
        FILM("Film"),
        DIZI("Dizi");

        private final String gorunenAd;

        IcerikTipi(String gorunenAd) {
            this.gorunenAd = gorunenAd;
        }

        @Override
        public String toString() {
            return gorunenAd;
        }
    }


    public static Icerik[] filtrele(Icerik[] kaynak, IcerikTipi tip, IzlemeDurumu durum, IcerikTuru tur, String arananKelime, int ayrilanSure) {
        if (kaynak == null) {
            return new Icerik[0];
        }

        // filtrelenen içeriklerin sayısı
        int uyanSayisi = 0;
        for (int i = 0; i < kaynak.length; i++) {
            if (kaynak[i] != null && uyuyorMu(kaynak[i], tip, durum, tur, arananKelime, ayrilanSure)) {
                uyanSayisi++;
            }
        }

        // filtrelenen içerik sayısı kadar dizi oluşturup bellekte yer ayırıyor
        Icerik[] sonuc = new Icerik[uyanSayisi];
        int sira = 0;
        for (int i = 0; i < kaynak.length; i++) {
            if (kaynak[i] != null && uyuyorMu(kaynak[i], tip, durum, tur, arananKelime, ayrilanSure)) {
                sonuc[sira] = kaynak[i];
                sira++;
            }
        }

        return sonuc;
    }

    private static boolean uyuyorMu(Icerik icerik, IcerikTipi tip, IzlemeDurumu durum, IcerikTuru tur, String arananKelime, int ayrilanSure) {

        if (tip == IcerikTipi.DIZI && !(icerik instanceof Dizi)) {
            return false;
        }
        if (tip == IcerikTipi.FILM && icerik instanceof Dizi) {
            return false;
        }

        
        if (durum != null && icerik.getIzlemeDurumu() != durum) {
            return false;
        }


        if (tur != null && icerik.getTur() != tur) {
            return false;
        }


        if (arananKelime != null && !arananKelime.trim().isEmpty()) {
            String ad = harfleriEsitle(icerik.getAd());
            String aranan = harfleriEsitle(arananKelime.trim());
            if (!ad.contains(aranan)) {
                return false;
            }
        }


        if (ayrilanSure > 0) {
            int gerekenSure;
            if (icerik instanceof Dizi) {
                gerekenSure = ((Dizi) icerik).getBolumBasiSure();
            } else {
                gerekenSure = icerik.getSure();
            }
            if (gerekenSure > ayrilanSure) {
                return false;
            }
        }

        return true;
    }


    private static String harfleriEsitle(String metin) {
            if (metin == null) {
                return "";
            }

            //ingilizce klavye kontrolü için mesela şemsiye ve semsiye yazımında aynısını bulsun diye
            return metin.toLowerCase(Locale.ROOT)
                .replace("\u0307", "")
                .replace("ı", "i")
                .replace("ş", "s")
                .replace("ğ", "g")
                .replace("ü", "u")
                .replace("ö", "o")
                .replace("ç", "c")
                .replaceAll("\\s+", " ");
    }

}