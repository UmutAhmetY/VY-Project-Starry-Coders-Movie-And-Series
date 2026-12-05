package model;

public abstract class Icerik {
    protected final int id;
    protected int sure;
    protected final String ad;
    protected final String tur;
    protected String izlemeDurumu;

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

    public int getSure() {
        return sure;
    }

    public void setSure(int sure) {
        this.sure = sure;
    }

    public String getAd() {
        return ad;
    }

    public String getTur() {
        return tur;
    }

    public String getIzlemeDurumu() {
        return izlemeDurumu;
    }

    public void setIzlemeDurumu(String izlemeDurumu) {
        this.izlemeDurumu = izlemeDurumu;
    }
}