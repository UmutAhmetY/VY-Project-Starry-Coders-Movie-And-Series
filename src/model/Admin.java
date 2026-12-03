package model;

public class Admin extends Kullanici{

    public void girisBilgileriKontrol(String kullaniciAdi, String sifre) {

    }

    public Admin(String kullaniciAdi, String sifre) {
        super(kullaniciAdi, sifre);
        kullaniciEkle(this);
    }

}
