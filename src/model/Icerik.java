package model;

public abstract class Icerik {
    protected final int id;
    protected int sure;
    protected final String ad;
    protected final IcerikTuru tur;
    protected IzlemeDurumu izlemeDurumu;

    public Icerik(int id, int sure, String ad, IcerikTuru tur, IzlemeDurumu izlemeDurumu) {
        this.id = id;
        this.sure = sure;
        this.ad = ad;
        this.tur = tur;
        this.izlemeDurumu = izlemeDurumu;
    }

    public Icerik(int id, int sure, String ad, IcerikTuru tur) {
        this(id, sure, ad, tur, IzlemeDurumu.IZLENMEDI);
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

    public IcerikTuru getTur() {
        return tur;
    }

    public IzlemeDurumu getIzlemeDurumu() {
        return izlemeDurumu;
    }

    public void setIzlemeDurumu(IzlemeDurumu izlemeDurumu) {
        this.izlemeDurumu = izlemeDurumu;
    }
}