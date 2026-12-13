package model;

public class Dizi extends Icerik {
    private int izlenenBolumSayisi;
    private int toplamBolumSayisi;
    private int bolumBasiSure;

    // Constructor
    public Dizi(int id, int sure, String ad, IcerikTuru tur, IzlemeDurumu izlemeDurumu, int bolumBasiSure, int izlenenBolumSayisi, int toplamBolumSayisi) {
        super(id, sure, ad, tur, izlemeDurumu);

        setBolumBasiSure(bolumBasiSure);
        setToplamBolumSayisi(toplamBolumSayisi);
        setIzlenenBolumSayisi(izlenenBolumSayisi);

        int hataPayi = sure/20;
        int sureKisitlamasi = (this.toplamBolumSayisi*this.bolumBasiSure) - hataPayi;
        int sureKisitlamasi2 = (this.toplamBolumSayisi*this.bolumBasiSure) + hataPayi;
        if (sure < sureKisitlamasi)
            this.sure = sureKisitlamasi;
        if (sure > sureKisitlamasi2)
            this.sure = sureKisitlamasi2;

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

    public boolean setIzlenenBolumSayisi(int izlenenBolumSayisi) {
        if (izlenenBolumSayisi < 0 || izlenenBolumSayisi > toplamBolumSayisi)
            return false;
        this.izlenenBolumSayisi = izlenenBolumSayisi;
        return true;
    }

    public int getToplamBolumSayisi() {
        return toplamBolumSayisi;
    }

    public boolean setToplamBolumSayisi(int toplamBolumSayisi) {
        if (toplamBolumSayisi <= 0)
            return false;
        this.toplamBolumSayisi = toplamBolumSayisi;
        return true;
    }

    public int getBolumBasiSure() {
        return bolumBasiSure;
    }

    public boolean setBolumBasiSure(int bolumBasiSure) {
        if (bolumBasiSure <= 0)
            return false;
        this.bolumBasiSure = bolumBasiSure;
        return true;
    }
}