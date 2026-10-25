package src.view;

abstract class icerik {
    protected int id;
    protected int sure;
    protected String ad;
    protected String tur;
    protected String izlemeDurumu;

    icerik(int id, int sure, String ad, String tur, String izlemeDurumu) {
        this.id = id;
        this.sure = sure;
        this.ad = ad;
        this.tur = tur;
        this.izlemeDurumu = izlemeDurumu;
    }

    public abstract double tamamlanmaOraniHesapla();

    int getid() {
        return id;
    }

    void setid(int id) {
        this.id = id;
    }

    int getsure() {
        return sure;
    }

    void setsure(int sure) {
        this.sure = sure;
    }

    String getad() {
        return ad;
    }

    void setad(String ad) {
        this.ad = ad;
    }

    String gettur() {
        return tur;
    }

    void settur(String tur) {
        this.tur = tur;
    }

    String getizlemeDurumu() {
        return izlemeDurumu;
    }

    void setizlemeDurumu(String izlemeDurumu) {
        this.izlemeDurumu = izlemeDurumu;
    }

}
