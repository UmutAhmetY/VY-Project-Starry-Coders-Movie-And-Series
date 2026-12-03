package persistence;

import model.Kullanici;
import model.Admin;
import model.NormalKullanici;
import java.io.*;

public class KullaniciDosyaIslemleri {
    private static final String DOSYA_YOLU = "kullanicilar.txt";

    public static void kullaniciKaydet(Kullanici kullanici) {
        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(DOSYA_YOLU, true))){
            String rol;
            if (kullanici instanceof Admin)
                rol = "ADMIN";
            else
                rol = "NORMAL";
            yazici.write(rol+";"+kullanici.getKullaniciAdi()+";"+kullanici.getSifre());
            yazici.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Kullanici[] tumKullanicilariDiziyeKaydet() {
        int kapasite = 10;
        int elemanSayisi = 0;
        Kullanici[] kullanicilar = new Kullanici[kapasite];
        File dosya = new File(DOSYA_YOLU);

        if (!(dosya.exists()))
            return new Kullanici[0];

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya))){
            String satir = okuyucu.readLine();

            while (satir != null) {
                if (satir.trim().isEmpty()) {
                    satir = okuyucu.readLine();
                    continue;
                }

                String[] parcalar = satir.split(";");
                String rol = parcalar[0];
                String kullaniciAdi = parcalar[1];
                String sifre = parcalar[2];

                if (kapasite == elemanSayisi) {
                    Kullanici[] geciciDizi = kullanicilar;
                    kapasite *= 2;
                    kullanicilar = new Kullanici[kapasite];

                    for (int i = 0; i < kapasite/2; i++) {
                        kullanicilar[i] = geciciDizi[i];
                    }
                }

                if (rol == "ADMIN")
                    kullanicilar[elemanSayisi++] = new Admin(kullaniciAdi, sifre);
                else
                    kullanicilar[elemanSayisi++] = new NormalKullanici(kullaniciAdi, sifre);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        Kullanici[] sonucDizisi = new Kullanici[elemanSayisi];

        for (int i = 0; i < sonucDizisi.length; i++) {
            sonucDizisi[i] = kullanicilar[i];
        }

        return sonucDizisi;
    }
}
