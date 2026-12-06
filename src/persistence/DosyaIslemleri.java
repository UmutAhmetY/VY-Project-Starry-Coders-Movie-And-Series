package persistence;

import model.Icerik;
import model.Film;
import model.Dizi;
import java.io.*;

public class DosyaIslemleri {
    private static final String ICERİK_DOSYALARI = "icerikler.txt";

    public static void icerikKaydet(Icerik icerik) {

        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(ICERİK_DOSYALARI, true))) {
            String contentType; // Değişken türü belirtmek için
            if (icerik instanceof Film) {
                contentType = "FILM";

                yazici.write(contentType + ";" + icerik.getId() + ";" + icerik.getAd() + ";"
                        + icerik.getSure() + ";" + icerik.getTur() + ";" + icerik.getIzlemeDurumu());

                yazici.newLine();
            } else {
                contentType = "DIZI";

                yazici.write(contentType + ";" + icerik.getId() + ";" + icerik.getAd() + ";"
                        + icerik.getSure() + ";" + icerik.getTur() + ";" + ((Dizi) icerik).getToplamBolumSayisi() + ";"
                        + ((Dizi) icerik).getBolumBasiSure() + ";" + ((Dizi) icerik).getIzlenenBolumSayisi() + ";"
                        + ((Dizi) icerik).getIzlemeDurumu());

                yazici.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
