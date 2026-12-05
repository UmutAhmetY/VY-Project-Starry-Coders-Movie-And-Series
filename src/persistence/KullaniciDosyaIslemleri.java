package persistence;

import model.Kullanici;
import model.Admin;
import model.NormalKullanici;
import java.io.*;
import java.util.Locale;

public class KullaniciDosyaIslemleri {
    private static final String DOSYA_YOLU = "kullanicilar.txt";

    public static String getDOSYA_YOLU() {
        return DOSYA_YOLU;
    }

    public static void txtDosyasinaKullaniciKaydet(Kullanici kullanici) {

        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(DOSYA_YOLU, true))){

            String tamIsim = "";
            String[] isimAyarla;
            isimAyarla = kullanici.getIsim().split("\\s+");

            for (int i = 0; i < isimAyarla.length; i++) {
                isimAyarla[i] = isimAyarla[i].trim().substring(0, 1).toUpperCase()+isimAyarla[i].trim().substring(1).toLowerCase();
                tamIsim = tamIsim+isimAyarla[i]+" ";
            }

            yazici.write(kullanici.getRol()+";"+tamIsim.trim()+";"+kullanici.getKullaniciAdi().trim().toLowerCase(Locale.ENGLISH)+";"+kullanici.getSifre());
            yazici.newLine();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static boolean txtDosyasinaNormalKullaniciKaydet(String isim, String kullaniciAdi, String sifre) {

        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(DOSYA_YOLU, true))){
            String rol = "NORMAL";

            String tamIsim = "";
            String[] isimAyarla;
            isimAyarla = isim.split("\\s+");

            for (int i = 0; i < isimAyarla.length; i++) {
                isimAyarla[i] = isimAyarla[i].trim().substring(0, 1).toUpperCase()+isimAyarla[i].trim().substring(1).toLowerCase();
                tamIsim = tamIsim+isimAyarla[i]+" ";
            }

            yazici.write(rol+";"+tamIsim.trim()+";"+kullaniciAdi.trim().toLowerCase(Locale.ENGLISH)+";"+sifre);
            yazici.newLine();
            return true;
        } catch (IOException e) {

            e.printStackTrace();
            return false;
        }
    }

    public static Kullanici[] tumKullanicilariDiziOlarakDondur() {
        int kapasite = 10;
        int elemanSayisi = 0;
        Kullanici[] kullanicilar = new Kullanici[kapasite];
        File dosya = new File(DOSYA_YOLU);

        if (!(dosya.exists()))
            return new Kullanici[0];

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya))){
            
            String satir;
            while ((satir = okuyucu.readLine()) != null) {

                if (satir.trim().isEmpty())
                    continue;

                String[] parcalar = satir.split(";");
                String rol = parcalar[0];
                String isim = parcalar[1];
                String kullaniciAdi = parcalar[2];
                String sifre = parcalar[3];

                if (kapasite == elemanSayisi) {
                    Kullanici[] geciciDizi = kullanicilar;
                    kapasite *= 2;
                    kullanicilar = new Kullanici[kapasite];

                    for (int j = 0; j < kapasite/2; j++) {
                        kullanicilar[j] = geciciDizi[j];
                    }
                }

                if (rol.equals("ADMIN"))
                    kullanicilar[elemanSayisi++] = new Admin(rol, isim, kullaniciAdi, sifre);

                else
                    kullanicilar[elemanSayisi++] = new NormalKullanici(rol, isim, kullaniciAdi, sifre);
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


    public static boolean buKullaniciAdindaBiriVarMi(String kullaniciAdi) {
        File dosya = new File(DOSYA_YOLU);
        if (!(dosya.exists()))
            return true; //dosya olmadığı için true demek zorundayız.

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosya))) {


            
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                if (satir.trim().isEmpty())
                    continue;

                String[] ayrik = satir.split(";");
                String ad = ayrik[1];
                if (!(ad.equals(kullaniciAdi)))
                    continue;

                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

}
