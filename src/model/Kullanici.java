package model;

import java.util.Locale;

import service.IzlemePlani;

public abstract class Kullanici {
    protected String kullaniciAdi;
    protected String sifre;
    protected String rol;
    protected String isim;
    protected IzlemePlani izlemePlani;
    

    public IzlemePlani getIzlemePlani() {
        return izlemePlani;
    }

    public boolean setIzlemePlani(IzlemePlani izlemePlani) {
        this.izlemePlani = izlemePlani;
        return true;
    }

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

    public boolean setIsim(String isim) {
        if (isim ==  null || isim.trim().length() < 3 || isim.trim().length() > 30 || !(isim.matches(("^[a-zA-ZçÇğĞıİöÖşŞüÜ; ]+$"))))
            return false;

        this.isim = isim.trim(); 
        return true;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }

    public boolean setSifre(String sifre) {
        if (sifre == null || sifre.contains(";") || sifre.length() < 6) {
            return false;
        }
        this.sifre = sifre;
        return true;
    }

    public boolean setKullaniciAdi(String kullaniciAdi) {
        if (kullaniciAdi == null || kullaniciAdi.contains(" ") || kullaniciAdi.trim().length() < 4 || kullaniciAdi.trim().length() > 15 || !(kullaniciAdi.matches("^[a-zA-Z0-9_]+$")))
            return false;
        this.kullaniciAdi = kullaniciAdi.trim().toLowerCase(Locale.ENGLISH);
        return true;
    }

    public Kullanici(String rol, String isim, String kullaniciAdi, String sifre) {
        setRol(rol);
        setIsim(isim);
        setKullaniciAdi(kullaniciAdi);
        setSifre(sifre);
        this.izlemePlani = new IzlemePlani();
    }


}