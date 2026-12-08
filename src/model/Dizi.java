package model;

public class Dizi extends Icerik {
    private int izlenenBolumSayisi;
    private int toplamBolumSayisi;
    private int bolumBasiSure;

    // Constructor
    public Dizi(int id, int sure, String ad, IcerikTuru tur, IzlemeDurumu izlemeDurumu, int bolumBasiSure,
            int izlenenBolumSayisi, int toplamBolumSayisi) {
        super(id, sure, ad, tur, izlemeDurumu);
        this.bolumBasiSure = bolumBasiSure;
        this.izlenenBolumSayisi = izlenenBolumSayisi;
        this.toplamBolumSayisi = toplamBolumSayisi;
    }

    @Override
    public double tamamlanmaOraniHesapla() {
        if (toplamBolumSayisi == 0)
            return 0.0;
        return ((double) izlenenBolumSayisi / toplamBolumSayisi) * 100.0;
    }

    public void izlenenBolumArttir() {
        if (izlenenBolumSayisi < toplamBolumSayisi) {
            izlenenBolumSayisi++;
        }
    }

    // Getter ve Setter Metotları (Harf büyüklüklerine dikkat)
    public int getIzlenenBolumSayisi() {
        return izlenenBolumSayisi;
    }

    public void setIzlenenBolumSayisi(int izlenenBolumSayisi) {
        this.izlenenBolumSayisi = izlenenBolumSayisi;
    }

    public int getToplamBolumSayisi() {
        return toplamBolumSayisi;
    }

    public void setToplamBolumSayisi(int toplamBolumSayisi) {
        this.toplamBolumSayisi = toplamBolumSayisi;
    }

    public int getBolumBasiSure() {
        return bolumBasiSure;
    }

    public void setBolumBasiSure(int bolumBasiSure) {
        this.bolumBasiSure = bolumBasiSure;
    }
}