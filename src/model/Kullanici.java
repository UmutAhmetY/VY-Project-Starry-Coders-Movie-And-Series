package model;

import service.IzlemePlani;

public abstract class Kullanici {
    protected String kullaniciAdi;
    protected String sifre;
    protected String rol;
    protected String isim;
    private int izlemePlaniKapasitesi = 2;
    private int mevcutIzlemePlaniSayisi = 0;
    protected IzlemePlani[] izlemePlaniListeleri = new IzlemePlani[izlemePlaniKapasitesi];
    

    public void izlemePlaniListesiEkle() {
        izlemePlaniListeleri = new IzlemePlani[izlemePlaniKapasitesi];
    }

    public IzlemePlani[] getIzlemePlaniListeleri() {
        return izlemePlaniListeleri;
    }


    public void izlemePlaniOlustur() {

        int isaretci = 0;
        if (izlemePlaniKapasitesi == mevcutIzlemePlaniSayisi) {

            IzlemePlani[] geciciIzlemePlani = izlemePlaniListeleri;
            izlemePlaniKapasitesi *= 2;
            izlemePlaniListeleri = new IzlemePlani[izlemePlaniKapasitesi];

            for (int i = 0; i < geciciIzlemePlani.length; i++) {
                if (geciciIzlemePlani[i] != null) {
                    izlemePlaniListeleri[isaretci] = geciciIzlemePlani[i];
                    isaretci++;
                }
            }
        } 


        //BU METOT YARIM!!! HENÜZ TAMAMLANMADI DOKUNMA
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

    public void setIsim(String isim) {
        this.isim = isim;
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

    public Kullanici(String rol, String isim, String kullaniciAdi, String sifre) {
        setRol(rol);
        setIsim(isim);
        setKullaniciAdi(kullaniciAdi);
        setSifre(sifre);
    }

    public Kullanici() {
        
    }

}