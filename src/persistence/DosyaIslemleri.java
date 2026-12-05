package persistence;

<<<<<<< HEAD
import java.io.IOException;

import model.Icerik;
import service.IzlemePlani;

public class DosyaIslemleri {

    public void kayitYap(IzlemePlani plan, String dosyaYolu)
            throws IOException {

        Icerik[] icerikler = plan.getAktifIcerikler();

    }
}
=======
import model.Icerik;
import model.Film;
import model.Dizi;
import java.io.*;

public class DosyaIslemleri {
    private static final String ICERİK_DOSYALARI = "icerikler.txt";

    public static void icerikKaydet(Icerik icerik) {

        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(ICERİK_DOSYALARI, true))) {
            String contentType;
            if (icerik instanceof Film) {
                contentType = "FILM";
                yazici.write(contentType + ";" + icerik.getId() + ";" + icerik.getAd() + ";" + icerik.getSure());
                yazici.newLine();
            } else {
                contentType = "DIZI";
                yazici.write(contentType + ";" + ((Dizi) icerik).getAd() + ";" + ((Dizi) icerik).getTur() + ";"
                        + ((Dizi) icerik).getSure());
                yazici.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
>>>>>>> a1de0a2224dd47b61177691f749c3b76c3bcfbaf
