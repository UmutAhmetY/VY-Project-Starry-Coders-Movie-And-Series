package model;

public class NormalKullanici extends Kullanici {

    @Override
    public void girisBilgileriKontrol(String kullaniciAdi, String sifre) {
        
    }

    /*public NormalKullanici kullaniciOlustur(String kullaniciAdi, String sifre) {
        
        return kullanici;
    }*/

        public NormalKullanici(String rol, String isim, String kullaniciAdi, String sifre) {
            super(rol, isim, kullaniciAdi, sifre);
        }

        public NormalKullanici() {
            
        }
} 