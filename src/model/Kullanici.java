package model;

public abstract class Kullanici {
    private int kullaniciKapasitesi = 5;
    private int kullaniciSayisi;
    protected String kullaniciAdi;
    protected String sifre;
    private Kullanici[] kullanicilar = new Kullanici[kullaniciKapasitesi];

    public abstract void girisBilgileriKontrol(String kullaniciAdi, String sifre);

    public int getKullaniciKapasitesi() {
        return kullaniciKapasitesi;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }

    public boolean setSifre(String sifre) {
        if (sifre.trim().length() < 6 || sifre == null) {
            return false;
        }
        this.sifre = sifre;
        return true;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }

    public void kullaniciEkle(Kullanici kullanici) {
        for (int i = 0; i < kullanicilar.length; i++) {
            
            if (kullaniciKapasitesi == kullaniciSayisi) {
                Kullanici[] geciciDizi = kullanicilar;
                kullaniciKapasitesi *= 2;

                kullanicilar = new Kullanici[kullaniciKapasitesi];
                for (int j = 0; j < kullaniciKapasitesi/2; j++) {
                    kullanicilar[j] = geciciDizi[j];
                }
            }

            if (kullanicilar[i] != null)
                continue;
            else {
                kullanicilar[i] = kullanici;
                kullaniciSayisi++;
                return;
            }
        }
    }

    public Kullanici(String kullaniciAdi, String sifre) {
        setKullaniciAdi(kullaniciAdi);
        setSifre(sifre);
    }

}