package model;

public abstract class Kullanici {
    private int kullaniciKapasitesi = 5;
    private int kullaniciSayisi;
    protected String kullaniciAdi;
    protected String sifre;
    protected String rol;
    protected String isim;
    private Kullanici[] kullanicilar = new Kullanici[kullaniciKapasitesi];

    public abstract void girisBilgileriKontrol(String kullaniciAdi, String sifre);

    public String getRol() {
        return rol;
    }

    public String getIsim() {
        return isim;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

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

    public boolean setKullaniciAdi(String kullaniciAdi) {
        if (kullaniciAdi.contains(" ") || kullaniciAdi.trim().length() < 4 || kullaniciAdi == null || kullaniciAdi.trim().length() > 15)
            return false;
        this.kullaniciAdi = kullaniciAdi.trim();
        return true;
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

    public Kullanici(String rol, String isim, String kullaniciAdi, String sifre) {
        setRol(rol);
        setIsim(isim);
        setKullaniciAdi(kullaniciAdi);
        setSifre(sifre);
    }

    public Kullanici() {
        
    }

}