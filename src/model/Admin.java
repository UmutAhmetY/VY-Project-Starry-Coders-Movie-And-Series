package model;

public class Admin extends Kullanici {

    public void girisBilgileriKontrol(String kullaniciAdi, String sifre) {
        // Bu metot kasıtlı olarak boş bırakılmıştır çünkü admin giriş kontrolü
        // bu sınıf içinde değil, doğrudan arayüz üzerinden sağlanmaktadır.
    }

    public Admin(String rol, String isim, String kullaniciAdi, String sifre) {
        super(rol, isim, kullaniciAdi, sifre);
    }

}
