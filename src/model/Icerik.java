package model;

public abstract class Icerik {
    protected int id;
    protected int sure;
    protected String ad;
    protected String tur;
    protected String izlemeDurumu; //private/protected final araştır

    public Icerik(int id, int sure, String ad, String tur, String izlemeDurumu) {
        this.id = id;
        this.sure = sure;
        this.ad = ad;
        this.tur = tur;
        this.izlemeDurumu = izlemeDurumu;
    }

    public Icerik(int id, int sure, String ad, String tur) {
        this(id, sure, ad, tur, "İzlenmedi");
    }

    public abstract double tamamlanmaOraniHesapla();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSure() {
        return sure;
    }

    public void setSure(int sure) {
        this.sure = sure;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getTur() {
        return tur;
    }

    public void setTur(String tur) {
        this.tur = tur;
    }

    public String getIzlemeDurumu() {
        return izlemeDurumu;
    }

    public void setIzlemeDurumu(String izlemeDurumu) {
        this.izlemeDurumu = izlemeDurumu;
    }
}