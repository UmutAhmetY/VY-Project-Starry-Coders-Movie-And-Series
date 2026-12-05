package persistence;

import java.io.IOException;

import model.Icerik;
import service.IzlemePlani;

public class DosyaIslemleri {

    public void kayitYap(IzlemePlani plan, String dosyaYolu)
            throws IOException {

        Icerik[] icerikler = plan.getAktifIcerikler();

    }
}